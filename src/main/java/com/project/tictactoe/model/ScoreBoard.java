package com.project.tictactoe.model;

/**
 * Tracks the cumulative scores across multiple game rounds.
 * <p>
 * Maintains separate win counts for Player X and Player O,
 * as well as a count of drawn games.
 * </p>
 */
public class ScoreBoard {

    private int xWins;
    private int oWins;
    private int draws;

    /**
     * Creates a new ScoreBoard with all counts initialized to zero.
     */
    public ScoreBoard() {
        reset();
    }

    /**
     * Records a win for the specified player.
     *
     * @param player the player who won
     * @throws IllegalArgumentException if player is null
     */
    public void recordWin(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("Player cannot be null");
        }
        switch (player) {
            case X -> xWins++;
            case O -> oWins++;
        }
    }

    /**
     * Records a drawn game.
     */
    public void recordDraw() {
        draws++;
    }

    /**
     * Resets all scores to zero.
     */
    public void reset() {
        xWins = 0;
        oWins = 0;
        draws = 0;
    }

    /**
     * Returns the total number of games played.
     *
     * @return sum of all wins and draws
     */
    public int getTotalGames() {
        return xWins + oWins + draws;
    }

    public int getXWins() {
        return xWins;
    }

    public int getOWins() {
        return oWins;
    }

    public int getDraws() {
        return draws;
    }

    @Override
    public String toString() {
        return String.format("X: %d | Draws: %d | O: %d", xWins, draws, oWins);
    }
}
