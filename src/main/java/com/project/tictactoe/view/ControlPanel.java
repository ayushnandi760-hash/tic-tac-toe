package com.project.tictactoe.view;

import com.project.tictactoe.model.GameMode;
import com.project.tictactoe.util.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.geom.RoundRectangle2D;

/**
 * Control panel with game mode toggle buttons and action buttons.
 * <p>
 * Provides mode selection (PvP, Easy AI, Hard AI) as styled toggle
 * buttons and Restart/New Game action buttons with modern styling.
 * </p>
 */
public class ControlPanel extends JPanel {

    private final JButton[] modeButtons;
    private final JButton restartButton;
    private final JButton newGameButton;
    private GameMode selectedMode = GameMode.PVP;

    /**
     * Creates the control panel with mode selectors and action buttons.
     *
     * @param modeListener    listener for mode change events
     * @param restartListener listener for restart button
     * @param newGameListener listener for new game button
     */
    public ControlPanel(ActionListener modeListener, ActionListener restartListener,
                         ActionListener newGameListener) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(Constants.BG_PRIMARY);
        setOpaque(true);
        setBorder(BorderFactory.createEmptyBorder(
                Constants.PADDING_SM, Constants.PADDING_LG, Constants.PADDING_LG, Constants.PADDING_LG
        ));

        // Mode selector row
        JPanel modePanel = new JPanel(new GridLayout(1, 3, Constants.PADDING_SM, 0));
        modePanel.setBackground(Constants.BG_PRIMARY);
        modePanel.setOpaque(true);
        modePanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

        modeButtons = new JButton[GameMode.values().length];
        for (int i = 0; i < GameMode.values().length; i++) {
            GameMode mode = GameMode.values()[i];
            JButton btn = createModeButton(mode);
            btn.addActionListener(e -> {
                selectedMode = mode;
                updateModeButtonStates();
                modeListener.actionPerformed(e);
            });
            modeButtons[i] = btn;
            modePanel.add(btn);
        }

        // Action buttons row
        JPanel actionPanel = new JPanel(new GridLayout(1, 2, Constants.PADDING_SM, 0));
        actionPanel.setBackground(Constants.BG_PRIMARY);
        actionPanel.setOpaque(true);
        actionPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 44));

        restartButton = createActionButton("Restart Round", Constants.BG_SURFACE, Constants.TEXT_PRIMARY);
        restartButton.addActionListener(restartListener);

        newGameButton = createActionButton("New Game", Constants.ACCENT_PRIMARY, Color.WHITE);
        newGameButton.addActionListener(newGameListener);

        actionPanel.add(restartButton);
        actionPanel.add(newGameButton);

        add(modePanel);
        add(Box.createRigidArea(new Dimension(0, Constants.PADDING_SM)));
        add(actionPanel);

        // Set initial mode button states
        updateModeButtonStates();
    }

    /**
     * Returns the currently selected game mode.
     *
     * @return the selected GameMode
     */
    public GameMode getSelectedMode() {
        return selectedMode;
    }

    /**
     * Updates mode button visual states to reflect the current selection.
     */
    private void updateModeButtonStates() {
        for (int i = 0; i < modeButtons.length; i++) {
            GameMode mode = GameMode.values()[i];
            boolean isSelected = mode == selectedMode;
            JButton btn = modeButtons[i];

            btn.setBackground(isSelected ? Constants.ACCENT_PRIMARY : Constants.BG_SURFACE);
            btn.setForeground(isSelected ? Color.WHITE : Constants.TEXT_SECONDARY);
            btn.repaint();
        }
    }

    /**
     * Creates a styled mode toggle button.
     */
    private JButton createModeButton(GameMode mode) {
        JButton btn = new JButton(mode.getDisplayName()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                int w = getWidth();
                int h = getHeight();

                RoundRectangle2D rect = new RoundRectangle2D.Float(1, 1, w - 2, h - 2, 10, 10);
                g2.setColor(getBackground());
                g2.fill(rect);

                // Draw text centered
                g2.setFont(getFont());
                g2.setColor(getForeground());
                FontMetrics fm = g2.getFontMetrics();
                int textX = (w - fm.stringWidth(getText())) / 2;
                int textY = (h + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), textX, textY);

                g2.dispose();
            }
        };

        btn.setFont(Constants.FONT_MODE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 36));

        return btn;
    }

    /**
     * Creates a styled action button with rounded corners.
     */
    private JButton createActionButton(String text, Color bgColor, Color fgColor) {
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

                RoundRectangle2D rect = new RoundRectangle2D.Float(1, 1, w - 2, h - 2, 12, 12);

                Color bg = hovered ? brighter(bgColor) : bgColor;
                g2.setColor(bg);
                g2.fill(rect);

                // Draw text centered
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
        btn.setBackground(bgColor);
        btn.setForeground(fgColor);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(0, 44));

        return btn;
    }

    /**
     * Returns a slightly brighter version of the given color for hover effects.
     */
    private static Color brighter(Color c) {
        int r = Math.min(255, c.getRed() + 20);
        int g = Math.min(255, c.getGreen() + 20);
        int b = Math.min(255, c.getBlue() + 20);
        return new Color(r, g, b);
    }
}
