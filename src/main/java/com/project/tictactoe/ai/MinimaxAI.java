package com.project.tictactoe.ai;

import com.project.tictactoe.model.Board;
import com.project.tictactoe.model.Player;
import com.project.tictactoe.util.WinChecker;

/**
 * Hard AI using the Minimax algorithm with Alpha-Beta pruning.
 * <p>
 * This AI is unbeatable — it will always win or force a draw when playing optimally.
 * The minimax algorithm explores the complete game tree, evaluating every possible
 * future state to choose the move with the best guaranteed outcome.
 * </p>
 * <p>
 * Alpha-Beta pruning is applied to reduce the search space by eliminating
 * branches that cannot possibly influence the final decision.
 * </p>
 */
public class MinimaxAI implements AIStrategy {

    /** Score for a win (adjusted by depth to prefer faster wins). */
    private static final int WIN_SCORE = 100;

    /** Score for a loss. */
    private static final int LOSE_SCORE = -100;

    /** Score for a draw. */
    private static final int DRAW_SCORE = 0;

    @Override
    public int[] getMove(Board board, Player aiPlayer) {
        int bestScore = Integer.MIN_VALUE;
        int[] bestMove = null;

        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                if (board.isValidMove(row, col)) {
                    // Try this move
                    board.makeMove(row, col, aiPlayer);

                    // Evaluate using minimax (opponent's turn next, so minimizing)
                    int score = minimax(board, 0, false, aiPlayer,
                            Integer.MIN_VALUE, Integer.MAX_VALUE);

                    // Undo the move
                    board.undoMove(row, col);

                    // Track the best scoring move
                    if (score > bestScore) {
                        bestScore = score;
                        bestMove = new int[]{row, col};
                    }
                }
            }
        }

        if (bestMove == null) {
            throw new IllegalStateException("No available moves on the board");
        }

        return bestMove;
    }

    @Override
    public String getDifficultyName() {
        return "Hard";
    }

    /**
     * Recursive minimax algorithm with alpha-beta pruning.
     * <p>
     * Explores the game tree alternating between maximizing (AI's turn)
     * and minimizing (opponent's turn) players.
     * </p>
     *
     * @param board        the current board state
     * @param depth        the current recursion depth (used for preferring faster wins)
     * @param isMaximizing true if it's the AI's turn (maximizing), false for opponent
     * @param aiPlayer     the player the AI is controlling
     * @param alpha        the best value the maximizer can guarantee
     * @param beta         the best value the minimizer can guarantee
     * @return the evaluated score of the board position
     */
    private int minimax(Board board, int depth, boolean isMaximizing,
                        Player aiPlayer, int alpha, int beta) {

        // Terminal state checks
        if (WinChecker.hasPlayerWon(board, aiPlayer)) {
            return WIN_SCORE - depth; // Prefer faster wins
        }
        if (WinChecker.hasPlayerWon(board, aiPlayer.opponent())) {
            return LOSE_SCORE + depth; // Prefer slower losses
        }
        if (board.isFull()) {
            return DRAW_SCORE;
        }

        Player currentPlayer = isMaximizing ? aiPlayer : aiPlayer.opponent();

        if (isMaximizing) {
            int maxScore = Integer.MIN_VALUE;
            for (int row = 0; row < Board.SIZE; row++) {
                for (int col = 0; col < Board.SIZE; col++) {
                    if (board.isValidMove(row, col)) {
                        board.makeMove(row, col, currentPlayer);
                        int score = minimax(board, depth + 1, false, aiPlayer, alpha, beta);
                        board.undoMove(row, col);

                        maxScore = Math.max(maxScore, score);
                        alpha = Math.max(alpha, score);

                        // Beta cutoff — prune remaining branches
                        if (beta <= alpha) {
                            return maxScore;
                        }
                    }
                }
            }
            return maxScore;
        } else {
            int minScore = Integer.MAX_VALUE;
            for (int row = 0; row < Board.SIZE; row++) {
                for (int col = 0; col < Board.SIZE; col++) {
                    if (board.isValidMove(row, col)) {
                        board.makeMove(row, col, currentPlayer);
                        int score = minimax(board, depth + 1, true, aiPlayer, alpha, beta);
                        board.undoMove(row, col);

                        minScore = Math.min(minScore, score);
                        beta = Math.min(beta, score);

                        // Alpha cutoff — prune remaining branches
                        if (beta <= alpha) {
                            return minScore;
                        }
                    }
                }
            }
            return minScore;
        }
    }
}
