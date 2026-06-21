package com.project.tictactoe.ai;

import com.project.tictactoe.model.GameMode;

/**
 * Factory for creating AI strategy instances based on the game mode.
 * <p>
 * Follows the Factory Method design pattern to encapsulate the
 * creation logic for different AI difficulty levels.
 * </p>
 */
public final class AIFactory {

    private AIFactory() {
        // Utility class — prevent instantiation
    }

    /**
     * Creates and returns the appropriate AIStrategy for the given game mode.
     *
     * @param mode the current game mode
     * @return an AIStrategy instance, or null if the mode is PVP
     * @throws IllegalArgumentException if mode is null
     */
    public static AIStrategy createAI(GameMode mode) {
        if (mode == null) {
            throw new IllegalArgumentException("GameMode cannot be null");
        }

        return switch (mode) {
            case PVP -> null;
            case PVE_EASY -> new RandomAI();
            case PVE_HARD -> new MinimaxAI();
        };
    }
}
