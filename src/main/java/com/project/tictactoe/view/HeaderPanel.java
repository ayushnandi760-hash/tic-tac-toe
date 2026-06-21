package com.project.tictactoe.view;

import com.project.tictactoe.model.GameResult;
import com.project.tictactoe.model.GameState;
import com.project.tictactoe.model.Player;
import com.project.tictactoe.util.Constants;

import javax.swing.*;
import java.awt.*;

/**
 * Header panel displaying the game title and current status message.
 * <p>
 * The status bar dynamically shows whose turn it is, or the game result
 * when a round ends. Text color changes to match the active player.
 * </p>
 */
public class HeaderPanel extends JPanel {

    private final JLabel titleLabel;
    private final JLabel statusLabel;

    /**
     * Creates the header panel with title and status labels.
     */
    public HeaderPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Constants.BG_PRIMARY);
        setOpaque(true);
        setBorder(BorderFactory.createEmptyBorder(
                Constants.PADDING_LG, Constants.PADDING, Constants.PADDING_SM, Constants.PADDING
        ));

        // Title label
        titleLabel = new JLabel("Tic  Tac  Toe");
        titleLabel.setFont(Constants.FONT_TITLE);
        titleLabel.setForeground(Constants.TEXT_PRIMARY);
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Status label
        statusLabel = new JLabel("Player X's Turn");
        statusLabel.setFont(Constants.FONT_STATUS);
        statusLabel.setForeground(Constants.COLOR_X);
        statusLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(
                Constants.PADDING_SM, 0, 0, 0
        ));

        add(titleLabel);
        add(statusLabel);
    }

    /**
     * Updates the status message based on the current game state.
     *
     * @param state the current game state snapshot
     */
    public void updateStatus(GameState state) {
        GameResult result = state.gameResult();

        if (result.isGameOver()) {
            statusLabel.setText(result.getMessage());
            statusLabel.setForeground(getResultColor(result));
        } else {
            Player current = state.currentPlayer();
            statusLabel.setText("Player " + current.getSymbol() + "'s Turn");
            statusLabel.setForeground(
                    current == Player.X ? Constants.COLOR_X : Constants.COLOR_O
            );
        }
    }

    /**
     * Returns the appropriate color for a game result message.
     */
    private Color getResultColor(GameResult result) {
        return switch (result) {
            case X_WINS -> Constants.COLOR_X;
            case O_WINS -> Constants.COLOR_O;
            case DRAW -> Constants.COLOR_DRAW;
            default -> Constants.TEXT_PRIMARY;
        };
    }
}
