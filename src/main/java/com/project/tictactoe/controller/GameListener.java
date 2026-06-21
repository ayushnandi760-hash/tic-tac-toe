package com.project.tictactoe.controller;

import com.project.tictactoe.model.GameState;

/**
 * Observer interface for receiving game state change notifications.
 * <p>
 * Implementations (typically the view layer) register with the
 * {@link GameController} to be notified whenever the game state
 * changes, following the Observer design pattern.
 * </p>
 */
public interface GameListener {

    /**
     * Called whenever the game state has changed.
     * The provided state is an immutable snapshot that can be safely
     * read on the EDT for rendering.
     *
     * @param state the updated game state
     */
    void onGameStateChanged(GameState state);
}
