package com.project.tictactoe.model;

/**
 * Represents the possible outcomes of a game.
 */
public enum GameResult {

    X_WINS("Player X Wins!"),
    O_WINS("Player O Wins!"),
    DRAW("It's a Draw!"),
    IN_PROGRESS("Game in progress");

    private final String message;

    GameResult(String message) {
        this.message = message;
    }

    /**
     * Checks whether the game has concluded (win or draw).
     *
     * @return true if the game is over
     */
    public boolean isGameOver() {
        return this != IN_PROGRESS;
    }

    /**
     * Returns the winning player, or null if not a win result.
     *
     * @return the winning Player, or null for DRAW/IN_PROGRESS
     */
    public Player getWinner() {
        return switch (this) {
            case X_WINS -> Player.X;
            case O_WINS -> Player.O;
            default -> null;
        };
    }

    /**
     * Creates the appropriate win result for the given player.
     *
     * @param player the winning player
     * @return X_WINS or O_WINS
     */
    public static GameResult winFor(Player player) {
        return player == Player.X ? X_WINS : O_WINS;
    }

    public String getMessage() {
        return message;
    }

    @Override
    public String toString() {
        return message;
    }
}
