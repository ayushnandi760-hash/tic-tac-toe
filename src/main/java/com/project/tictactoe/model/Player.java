package com.project.tictactoe.model;

/**
 * Represents the two players in the game.
 * Each player has a display symbol used in the UI and game logic.
 */
public enum Player {

    X("X"),
    O("O");

    private final String symbol;

    Player(String symbol) {
        this.symbol = symbol;
    }

    /**
     * Returns the opposing player.
     *
     * @return the opponent of this player
     */
    public Player opponent() {
        return this == X ? O : X;
    }

    /**
     * Returns the display symbol for this player.
     *
     * @return the player's symbol string
     */
    public String getSymbol() {
        return symbol;
    }

    @Override
    public String toString() {
        return symbol;
    }
}
