package com.project.tictactoe.model;

/**
 * Represents the available game modes.
 * Determines whether the game is Player vs Player or Player vs Computer,
 * and in PvE mode, which AI difficulty level is used.
 */
public enum GameMode {

    PVP("Player vs Player"),
    PVE_EASY("vs Computer (Easy)"),
    PVE_HARD("vs Computer (Hard)");

    private final String displayName;

    GameMode(String displayName) {
        this.displayName = displayName;
    }

    /**
     * Checks whether this mode involves an AI opponent.
     *
     * @return true if the mode is Player vs Computer
     */
    public boolean isAgainstAI() {
        return this == PVE_EASY || this == PVE_HARD;
    }

    public String getDisplayName() {
        return displayName;
    }

    @Override
    public String toString() {
        return displayName;
    }
}
