package com.project.tictactoe.ai;

import com.project.tictactoe.model.Board;
import com.project.tictactoe.model.Player;

/**
 * Strategy interface for AI move computation.
 * <p>
 * Implementing classes define different difficulty levels by providing
 * their own logic for selecting the next move on the board.
 * This follows the Strategy design pattern.
 * </p>
 */
public interface AIStrategy {

    /**
     * Computes the best move for the AI player on the given board.
     *
     * @param board    the current board state (should not be modified)
     * @param aiPlayer the player the AI is controlling
     * @return an int array of {row, col} representing the chosen move
     */
    int[] getMove(Board board, Player aiPlayer);

    /**
     * Returns the display name of this AI difficulty level.
     *
     * @return a human-readable difficulty name
     */
    String getDifficultyName();
}
