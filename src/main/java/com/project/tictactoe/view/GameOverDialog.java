package com.project.tictactoe.view;

import com.project.tictactoe.model.GameResult;
import com.project.tictactoe.model.Player;
import com.project.tictactoe.util.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

/**
 * Custom modal dialog displayed when a game round ends.
 * <p>
 * Shows the game result (winner or draw) with appropriate styling
 * and provides options to play again or change the game mode.
 * </p>
 */
public class GameOverDialog extends JDialog {

    /**
     * Creates and displays the game over dialog.
     *
     * @param parent           the parent frame
     * @param result           the game result to display
     * @param playAgainAction  action for the "Play Again" button
     * @param changeModeAction action for the "Change Mode" button
     */
    public GameOverDialog(JFrame parent, GameResult result,
                           ActionListener playAgainAction,
                           ActionListener changeModeAction) {
        super(parent, "Game Over", true);

        setUndecorated(true);
        setBackground(new Color(0, 0, 0, 0));

        JPanel contentPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Semi-transparent dark background with rounded corners
                RoundRectangle2D rect = new RoundRectangle2D.Float(
                        0, 0, getWidth(), getHeight(), 24, 24
                );
                g2.setColor(new Color(0x1E1E2E, false));
                g2.fill(rect);

                // Border
                g2.setColor(Constants.BG_TERTIARY);
                g2.setStroke(new BasicStroke(2f));
                g2.draw(rect);

                g2.dispose();
            }
        };

        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setOpaque(false);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(32, 40, 32, 40));

        // Result icon/emoji
        String icon = getResultIcon(result);
        JLabel iconLabel = new JLabel(icon);
        iconLabel.setFont(new Font(Constants.FONT_FAMILY, Font.PLAIN, 48));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Result message
        JLabel messageLabel = new JLabel(result.getMessage());
        messageLabel.setFont(Constants.FONT_DIALOG_TITLE);
        messageLabel.setForeground(getResultColor(result));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageLabel.setBorder(BorderFactory.createEmptyBorder(12, 0, 8, 0));

        // Sub message
        String subText = getSubMessage(result);
        JLabel subLabel = new JLabel(subText);
        subLabel.setFont(Constants.FONT_DIALOG_MESSAGE);
        subLabel.setForeground(Constants.TEXT_SECONDARY);
        subLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 12, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.setMaximumSize(new Dimension(320, 44));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(24, 0, 0, 0));

        JButton changeModeBtn = createDialogButton("Change Mode", Constants.BG_SURFACE, Constants.TEXT_PRIMARY);
        changeModeBtn.addActionListener(e -> {
            dispose();
            changeModeAction.actionPerformed(e);
        });

        JButton playAgainBtn = createDialogButton("Play Again", Constants.ACCENT_PRIMARY, Color.WHITE);
        playAgainBtn.addActionListener(e -> {
            dispose();
            playAgainAction.actionPerformed(e);
        });

        buttonPanel.add(changeModeBtn);
        buttonPanel.add(playAgainBtn);

        contentPanel.add(iconLabel);
        contentPanel.add(messageLabel);
        contentPanel.add(subLabel);
        contentPanel.add(buttonPanel);

        setContentPane(contentPanel);
        pack();
        setLocationRelativeTo(parent);

        // Give "Play Again" focus by default
        SwingUtilities.invokeLater(playAgainBtn::requestFocusInWindow);
    }

    /**
     * Returns an emoji/icon character for the given result.
     */
    private String getResultIcon(GameResult result) {
        return switch (result) {
            case X_WINS, O_WINS -> "🏆";
            case DRAW -> "🤝";
            default -> "🎮";
        };
    }

    /**
     * Returns the appropriate color for the result message.
     */
    private Color getResultColor(GameResult result) {
        return switch (result) {
            case X_WINS -> Constants.COLOR_X;
            case O_WINS -> Constants.COLOR_O;
            case DRAW -> Constants.COLOR_DRAW;
            default -> Constants.TEXT_PRIMARY;
        };
    }

    /**
     * Returns a secondary description message for the result.
     */
    private String getSubMessage(GameResult result) {
        Player winner = result.getWinner();
        if (winner != null) {
            return "Player " + winner.getSymbol() + " dominated the board!";
        }
        return "Both players fought valiantly!";
    }

    /**
     * Creates a styled button for the dialog.
     */
    private JButton createDialogButton(String text, Color bgColor, Color fgColor) {
        JButton btn = new JButton(text) {
            private boolean hovered = false;

            {
                addMouseListener(new java.awt.event.MouseAdapter() {
                    @Override
                    public void mouseEntered(java.awt.event.MouseEvent e) {
                        hovered = true;
                        repaint();
                    }

                    @Override
                    public void mouseExited(java.awt.event.MouseEvent e) {
                        hovered = false;
                        repaint();
                    }
                });
            }

            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                RoundRectangle2D rect = new RoundRectangle2D.Float(0, 0, w, h, 12, 12);
                Color bg = hovered ? brighten(bgColor) : bgColor;
                g2.setColor(bg);
                g2.fill(rect);

                g2.setFont(getFont());
                g2.setColor(fgColor);
                FontMetrics fm = g2.getFontMetrics();
                int textX = (w - fm.stringWidth(getText())) / 2;
                int textY = (h + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), textX, textY);

                g2.dispose();
            }
        };

        btn.setFont(Constants.FONT_BUTTON);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(150, 40));

        return btn;
    }

    private static Color brighten(Color c) {
        return new Color(
                Math.min(255, c.getRed() + 20),
                Math.min(255, c.getGreen() + 20),
                Math.min(255, c.getBlue() + 20)
        );
    }
}
