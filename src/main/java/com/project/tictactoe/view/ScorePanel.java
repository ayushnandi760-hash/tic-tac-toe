package com.project.tictactoe.view;

import com.project.tictactoe.model.GameState;
import com.project.tictactoe.model.Player;
import com.project.tictactoe.util.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Panel displaying the cumulative score for X wins, draws, and O wins.
 * <p>
 * Uses a card-style layout with three sections. The active player's
 * section is highlighted with their color for visual clarity.
 * </p>
 */
public class ScorePanel extends JPanel {

    private final ScoreCard xCard;
    private final ScoreCard drawCard;
    private final ScoreCard oCard;

    /**
     * Creates the score panel with three score cards.
     */
    public ScorePanel() {
        setLayout(new GridLayout(1, 3, Constants.PADDING_SM, 0));
        setBackground(Constants.BG_PRIMARY);
        setOpaque(true);
        setBorder(BorderFactory.createEmptyBorder(
                Constants.PADDING_SM, Constants.PADDING_LG, Constants.PADDING_SM, Constants.PADDING_LG
        ));

        xCard = new ScoreCard("PLAYER X", "0", Constants.COLOR_X);
        drawCard = new ScoreCard("DRAWS", "0", Constants.COLOR_DRAW);
        oCard = new ScoreCard("PLAYER O", "0", Constants.COLOR_O);

        add(xCard);
        add(drawCard);
        add(oCard);

        setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
    }

    /**
     * Updates the score display based on the current game state.
     *
     * @param state the current game state snapshot
     */
    public void updateScores(GameState state) {
        xCard.updateValue(String.valueOf(state.xWins()));
        drawCard.updateValue(String.valueOf(state.draws()));
        oCard.updateValue(String.valueOf(state.oWins()));

        // Highlight active player's card
        boolean gameOver = state.isGameOver();
        Player current = state.currentPlayer();

        xCard.setHighlighted(!gameOver && current == Player.X);
        oCard.setHighlighted(!gameOver && current == Player.O);
        drawCard.setHighlighted(false);
    }

    // ======================== Inner Class: ScoreCard ========================

    /**
     * A single score card showing a label, value, and accent color.
     */
    private static class ScoreCard extends JPanel {

        private final JLabel valueLabel;
        private final Color accentColor;
        private boolean isHighlighted = false;

        ScoreCard(String title, String value, Color accentColor) {
            this.accentColor = accentColor;
            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setOpaque(false);

            // Title label
            JLabel titleLabel = new JLabel(title);
            titleLabel.setFont(Constants.FONT_SCORE_LABEL);
            titleLabel.setForeground(Constants.TEXT_SECONDARY);
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            // Value label
            valueLabel = new JLabel(value);
            valueLabel.setFont(Constants.FONT_SCORE_VALUE);
            valueLabel.setForeground(accentColor);
            valueLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            add(Box.createVerticalGlue());
            add(titleLabel);
            add(Box.createRigidArea(new Dimension(0, 2)));
            add(valueLabel);
            add(Box.createVerticalGlue());
        }

        void updateValue(String value) {
            valueLabel.setText(value);
        }

        void setHighlighted(boolean highlighted) {
            this.isHighlighted = highlighted;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // Background card
            RoundRectangle2D card = new RoundRectangle2D.Float(
                    3, 3, w - 6, h - 6, 12, 12
            );
            g2.setColor(Constants.BG_SECONDARY);
            g2.fill(card);

            // Highlight border for active player
            if (isHighlighted) {
                g2.setColor(new Color(
                        accentColor.getRed(),
                        accentColor.getGreen(),
                        accentColor.getBlue(),
                        80
                ));
                g2.setStroke(new BasicStroke(2f));
                g2.draw(card);
            }

            g2.dispose();
            super.paintComponent(g);
        }
    }
}
