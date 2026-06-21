package com.project.tictactoe.model;

import java.util.Collections;
import java.util.List;

/**
 * An immutable snapshot of the complete game state.
 * <p>
 * This record is used to transfer state from the controller to the view
 * in a thread-safe, read-only manner. The view can query this object
 * to render the UI without directly accessing mutable model objects.
 * </p>
 *
 * @param board        a defensive copy of the current board
 * @param currentPlayer the player whose turn it is (or was, if game is over)
 * @param gameResult   the current result (in-progress, win, or draw)
 * @param gameMode     the active game mode
 * @param xWins        cumulative wins for Player X
 * @param oWins        cumulative wins for Player O
 * @param draws        cumulative draw count
 * @param winningCells coordinates of the winning line, empty if no winner
 */
public record GameState(
        Board board,
        Player currentPlayer,
        GameResult gameResult,
        GameMode gameMode,
        int xWins,
        int oWins,
        int draws,
        List<int[]> winningCells
) {
    /**
     * Compact constructor to ensure winningCells is never null and is unmodifiable.
     */
    public GameState {
        winningCells = winningCells == null
                ? Collections.emptyList()
                : Collections.unmodifiableList(winningCells);
    }

    /**
     * Convenience check for whether the game has ended.
     *
     * @return true if the game result indicates a win or draw
     */
    public boolean isGameOver() {
        return gameResult.isGameOver();
    }

    /**
     * Checks if a cell at the given coordinates is part of the winning line.
     *
     * @param row the row index
     * @param col the column index
     * @return true if the cell is a winning cell
     */
    public boolean isWinningCell(int row, int col) {
        return winningCells.stream()
                .anyMatch(cell -> cell[0] == row && cell[1] == col);
    }
}
