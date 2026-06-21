package com.project.tictactoe.controller;

import com.project.tictactoe.ai.AIFactory;
import com.project.tictactoe.ai.AIStrategy;
import com.project.tictactoe.model.*;
import com.project.tictactoe.util.Constants;
import com.project.tictactoe.util.SoundManager;
import com.project.tictactoe.util.WinChecker;
import com.project.tictactoe.util.WinChecker.WinCheckResult;

import javax.swing.Timer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Central controller orchestrating all game logic and flow.
 * <p>
 * The GameController owns the model objects (Board, ScoreBoard) and
 * manages the game lifecycle: processing moves, checking win conditions,
 * triggering AI moves, and notifying listeners of state changes.
 * </p>
 * <p>
 * It follows the Single Responsibility Principle by delegating win checking
 * to {@link WinChecker} and AI move computation to {@link AIStrategy}.
 * </p>
 */
public class GameController {

    private final Board board;
    private final ScoreBoard scoreBoard;
    private final List<GameListener> listeners;

    private Player currentPlayer;
    private GameMode gameMode;
    private GameResult gameResult;
    private AIStrategy aiStrategy;
    private List<int[]> winningCells;
    private boolean isAIThinking;

    /**
     * Creates a new GameController with default settings.
     * Starts in PvP mode with Player X going first.
     */
    public GameController() {
        this.board = new Board();
        this.scoreBoard = new ScoreBoard();
        this.listeners = new ArrayList<>();
        this.winningCells = Collections.emptyList();
        this.isAIThinking = false;

        // Default: Player vs Player, X starts
        this.gameMode = GameMode.PVP;
        this.currentPlayer = Player.X;
        this.gameResult = GameResult.IN_PROGRESS;
    }

    // ======================== Listener Management ========================

    /**
     * Registers a listener to receive game state updates.
     *
     * @param listener the listener to add
     */
    public void addListener(GameListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    /**
     * Removes a previously registered listener.
     *
     * @param listener the listener to remove
     */
    public void removeListener(GameListener listener) {
        listeners.remove(listener);
    }

    // ======================== Game Actions ========================

    /**
     * Handles a cell click from the view.
     * <p>
     * Validates the move, updates the board, checks for win/draw,
     * and triggers the AI move if applicable.
     * </p>
     *
     * @param row the row index (0-2)
     * @param col the column index (0-2)
     */
    public void handleCellClick(int row, int col) {
        // Ignore clicks when game is over or AI is thinking
        if (gameResult.isGameOver() || isAIThinking) {
            return;
        }
        
        // Play error sound and ignore if cell is occupied
        if (!board.isValidMove(row, col)) {
            SoundManager.playError();
            return;
        }

        // Make the human player's move
        executeMove(row, col);

        // If the game is still in progress and we're in AI mode, trigger AI
        if (!gameResult.isGameOver() && gameMode.isAgainstAI()) {
            triggerAIMove();
        }
    }

    /**
     * Restarts the current game round.
     * Clears the board and resets to Player X's turn, but preserves scores and mode.
     */
    public void restartGame() {
        board.reset();
        currentPlayer = Player.X;
        gameResult = GameResult.IN_PROGRESS;
        winningCells = Collections.emptyList();
        isAIThinking = false;
        notifyListeners();
    }

    /**
     * Starts a completely new game with the specified mode.
     * Resets the board, scores, and configures the AI strategy.
     *
     * @param mode the game mode to switch to
     */
    public void newGame(GameMode mode) {
        this.gameMode = mode;
        this.aiStrategy = AIFactory.createAI(mode);
        scoreBoard.reset();
        restartGame();
    }

    /**
     * Switches to a new game mode, resetting scores.
     *
     * @param mode the new game mode
     */
    public void changeMode(GameMode mode) {
        newGame(mode);
    }

    /**
     * Resets only the scores while keeping the current mode.
     */
    public void resetScores() {
        scoreBoard.reset();
        notifyListeners();
    }

    // ======================== State Query ========================

    /**
     * Creates an immutable snapshot of the current game state.
     *
     * @return the current GameState
     */
    public GameState getGameState() {
        return new GameState(
                board.getCopy(),
                currentPlayer,
                gameResult,
                gameMode,
                scoreBoard.getXWins(),
                scoreBoard.getOWins(),
                scoreBoard.getDraws(),
                winningCells
        );
    }

    /**
     * Returns the current game mode.
     *
     * @return the active GameMode
     */
    public GameMode getGameMode() {
        return gameMode;
    }

    /**
     * Returns whether the AI is currently computing a move.
     *
     * @return true if the AI is thinking
     */
    public boolean isAIThinking() {
        return isAIThinking;
    }

    // ======================== Private Helpers ========================

    /**
     * Executes a move at the given position for the current player.
     * Updates the board, checks for win/draw, switches turns, and notifies listeners.
     */
    private void executeMove(int row, int col) {
        board.makeMove(row, col, currentPlayer);

        // Check for win or draw
        WinCheckResult result = WinChecker.checkWin(board);
        gameResult = result.result();
        winningCells = result.winningCells();

        if (gameResult.isGameOver()) {
            // Record the result in the scoreboard
            Player winner = gameResult.getWinner();
            if (winner != null) {
                scoreBoard.recordWin(winner);
                SoundManager.playWin();
            } else {
                scoreBoard.recordDraw();
                SoundManager.playDraw();
            }
        } else {
            SoundManager.playClick();
            // Switch to the next player's turn
            currentPlayer = currentPlayer.opponent();
        }

        notifyListeners();
    }

    /**
     * Triggers the AI to make its move after a short delay.
     * The delay provides visual feedback that the AI is "thinking"
     * and prevents the UI from feeling instantaneous.
     */
    private void triggerAIMove() {
        if (aiStrategy == null) {
            return;
        }

        isAIThinking = true;
        notifyListeners();

        // Use a Swing Timer for the delay so it fires on the EDT
        Timer timer = new Timer(Constants.AI_MOVE_DELAY_MS, e -> {
            if (!gameResult.isGameOver()) {
                int[] move = aiStrategy.getMove(board, currentPlayer);
                executeMove(move[0], move[1]);
            }
            isAIThinking = false;
            notifyListeners();
        });
        timer.setRepeats(false);
        timer.start();
    }

    /**
     * Notifies all registered listeners of a state change.
     */
    private void notifyListeners() {
        GameState state = getGameState();
        for (GameListener listener : listeners) {
            listener.onGameStateChanged(state);
        }
    }
}
