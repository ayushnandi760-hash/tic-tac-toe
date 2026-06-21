package com.project.tictactoe.model;

/**
 * Represents the 3x3 Tic-Tac-Toe game board.
 * <p>
 * The board maintains a grid of {@link CellState} values and provides
 * methods for making moves, querying cell states, and resetting the board.
 * All cell coordinates use zero-based row and column indices.
 * </p>
 */
public class Board {

    /** The fixed size of the board (3x3). */
    public static final int SIZE = 3;

    private final CellState[][] grid;

    /**
     * Creates a new empty board with all cells set to {@link CellState#EMPTY}.
     */
    public Board() {
        grid = new CellState[SIZE][SIZE];
        reset();
    }

    /**
     * Private constructor for creating a deep copy of the board.
     *
     * @param source the grid to copy from
     */
    private Board(CellState[][] source) {
        grid = new CellState[SIZE][SIZE];
        for (int row = 0; row < SIZE; row++) {
            System.arraycopy(source[row], 0, grid[row], 0, SIZE);
        }
    }

    /**
     * Places a player's mark at the specified cell.
     *
     * @param row    the row index (0-2)
     * @param col    the column index (0-2)
     * @param player the player making the move
     * @return true if the move was successfully made
     * @throws IllegalArgumentException if coordinates are out of bounds
     * @throws IllegalStateException    if the cell is already occupied
     */
    public boolean makeMove(int row, int col, Player player) {
        validateCoordinates(row, col);

        if (!grid[row][col].isEmpty()) {
            throw new IllegalStateException(
                    String.format("Cell (%d, %d) is already occupied by %s", row, col, grid[row][col])
            );
        }

        grid[row][col] = CellState.fromPlayer(player);
        return true;
    }

    /**
     * Checks whether a move at the given coordinates would be valid.
     *
     * @param row the row index (0-2)
     * @param col the column index (0-2)
     * @return true if the cell is within bounds and empty
     */
    public boolean isValidMove(int row, int col) {
        return isInBounds(row, col) && grid[row][col].isEmpty();
    }

    /**
     * Checks whether the board is completely filled with no empty cells.
     *
     * @return true if every cell is occupied
     */
    public boolean isFull() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (grid[row][col].isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Returns the state of the cell at the specified coordinates.
     *
     * @param row the row index (0-2)
     * @param col the column index (0-2)
     * @return the CellState at the given position
     * @throws IllegalArgumentException if coordinates are out of bounds
     */
    public CellState getCell(int row, int col) {
        validateCoordinates(row, col);
        return grid[row][col];
    }

    /**
     * Resets all cells on the board to {@link CellState#EMPTY}.
     */
    public void reset() {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                grid[row][col] = CellState.EMPTY;
            }
        }
    }

    /**
     * Creates an independent deep copy of this board.
     * Modifications to the copy do not affect the original.
     *
     * @return a new Board with identical cell states
     */
    public Board getCopy() {
        return new Board(grid);
    }

    /**
     * Undoes a move by setting the specified cell back to EMPTY.
     * Used internally by the Minimax AI for exploring game trees.
     *
     * @param row the row index (0-2)
     * @param col the column index (0-2)
     */
    public void undoMove(int row, int col) {
        validateCoordinates(row, col);
        grid[row][col] = CellState.EMPTY;
    }

    /**
     * Counts the number of empty cells remaining on the board.
     *
     * @return the number of unoccupied cells
     */
    public int getEmptyCellCount() {
        int count = 0;
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (grid[row][col].isEmpty()) {
                    count++;
                }
            }
        }
        return count;
    }

    // ======================== Private Helpers ========================

    private boolean isInBounds(int row, int col) {
        return row >= 0 && row < SIZE && col >= 0 && col < SIZE;
    }

    private void validateCoordinates(int row, int col) {
        if (!isInBounds(row, col)) {
            throw new IllegalArgumentException(
                    String.format("Coordinates (%d, %d) are out of bounds. Valid range: 0-%d", row, col, SIZE - 1)
            );
        }
    }

    @Override
    public String toString() {
        var sb = new StringBuilder();
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                sb.append("[").append(grid[row][col]).append("]");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
