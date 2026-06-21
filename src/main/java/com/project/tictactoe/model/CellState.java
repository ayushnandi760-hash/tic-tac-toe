package com.project.tictactoe.model;

/**
 * Represents the state of a single cell on the board.
 * A cell can be empty, or occupied by player X or player O.
 */
public enum CellState {

    EMPTY(" "),
    X("X"),
    O("O");

    private final String symbol;

    CellState(String symbol) {
        this.symbol = symbol;
    }

    /**
     * Converts a Player enum value to the corresponding CellState.
     *
     * @param player the player to convert
     * @return the CellState matching the player
     * @throws IllegalArgumentException if player is null
     */
    public static CellState fromPlayer(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        return switch (player) {
            case X -> X;
            case O -> O;
        };
    }

    /**
     * Checks whether this cell is empty.
     *
     * @return true if the cell is not occupied
     */
    public boolean isEmpty() {
        return this == EMPTY;
    }

    public String getSymbol() {
        return symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}
