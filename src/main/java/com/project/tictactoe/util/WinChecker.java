package com.project.tictactoe.util;

import com.project.tictactoe.model.Board;
import com.project.tictactoe.model.CellState;
import com.project.tictactoe.model.GameResult;
import com.project.tictactoe.model.Player;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Utility class responsible for checking the board for win conditions and draws.
 * <p>
 * Evaluates all eight possible winning lines (3 rows, 3 columns, 2 diagonals)
 * and returns both the game result and the coordinates of the winning cells.
 * </p>
 */
public final class WinChecker {

    /**
     * Holds the result of a win check, containing the game result
     * and the list of cell coordinates forming the winning line.
     *
     * @param result       the game result (win, draw, or in-progress)
     * @param winningCells the list of [row, col] pairs for the winning line
     */
    public record WinCheckResult(GameResult result, List<int[]> winningCells) {
        public WinCheckResult {
            winningCells = winningCells == null
                    ? Collections.emptyList()
                    : Collections.unmodifiableList(winningCells);
        }
    }

    /**
     * All eight possible winning lines on a 3x3 board.
     * Each line is an array of three [row, col] coordinate pairs.
     */
    private static final int[][][] WIN_LINES = {
            // Rows
            {{0, 0}, {0, 1}, {0, 2}},
            {{1, 0}, {1, 1}, {1, 2}},
            {{2, 0}, {2, 1}, {2, 2}},
            // Columns
            {{0, 0}, {1, 0}, {2, 0}},
            {{0, 1}, {1, 1}, {2, 1}},
            {{0, 2}, {1, 2}, {2, 2}},
            // Diagonals
            {{0, 0}, {1, 1}, {2, 2}},
            {{0, 2}, {1, 1}, {2, 0}}
    };

    private WinChecker() {
        // Utility class — prevent instantiation
    }

    /**
     * Evaluates the current board state and determines the game result.
     *
     * @param board the board to evaluate
     * @return a WinCheckResult containing the result and any winning cell coordinates
     * @throws IllegalArgumentException if board is null
     */
    public static WinCheckResult checkWin(Board board) {
        if (board == null) {
            throw new IllegalArgumentException("Board cannot be null");
        }

        // Check each possible winning line
        for (int[][] line : WIN_LINES) {
            CellState first = board.getCell(line[0][0], line[0][1]);
            CellState second = board.getCell(line[1][0], line[1][1]);
            CellState third = board.getCell(line[2][0], line[2][1]);

            if (!first.isEmpty() && first == second && second == third) {
                // Found a winning line
                Player winner = (first == CellState.X) ? Player.X : Player.O;
                List<int[]> winningCells = new ArrayList<>();
                for (int[] cell : line) {
                    winningCells.add(new int[]{cell[0], cell[1]});
                }
                return new WinCheckResult(GameResult.winFor(winner), winningCells);
            }
        }

        // No winner — check for draw
        if (board.isFull()) {
            return new WinCheckResult(GameResult.DRAW, Collections.emptyList());
        }

        // Game still in progress
        return new WinCheckResult(GameResult.IN_PROGRESS, Collections.emptyList());
    }

    /**
     * Quick check for whether a specific player has won.
     * Useful for AI evaluation without creating full result objects.
     *
     * @param board  the board to check
     * @param player the player to check for a win
     * @return true if the player has a winning line
     */
    public static boolean hasPlayerWon(Board board, Player player) {
        CellState target = CellState.fromPlayer(player);

        for (int[][] line : WIN_LINES) {
            if (board.getCell(line[0][0], line[0][1]) == target
                    && board.getCell(line[1][0], line[1][1]) == target
                    && board.getCell(line[2][0], line[2][1]) == target) {
                return true;
            }
        }
        return false;
    }
}
