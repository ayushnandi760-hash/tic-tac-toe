package com.project.tictactoe.view;

import com.project.tictactoe.controller.GameController;
import com.project.tictactoe.controller.GameListener;
import com.project.tictactoe.model.GameMode;
import com.project.tictactoe.model.GameState;
import com.project.tictactoe.util.Constants;

import javax.swing.*;
import java.awt.*;

/**
 * Main application window that assembles all view components.
 * <p>
 * Implements {@link GameListener} to receive state change notifications
 * from the controller and propagate updates to child panels.
 * Manages the overall layout, game over dialog display, and user interactions.
 * </p>
 */
public class MainFrame extends JFrame implements GameListener {

    private final GameController controller;
    private final HeaderPanel headerPanel;
    private final BoardPanel boardPanel;
    private final ScorePanel scorePanel;
    private final ControlPanel controlPanel;

    /** Timer to delay showing the game over dialog for a smooth experience. */
    private Timer gameOverTimer;

    /**
     * Creates the main application window and wires all components.
     *
     * @param controller the game controller to interact with
     */
    public MainFrame(GameController controller) {
        super("Tic Tac Toe");
        this.controller = controller;

        // Window setup
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(Constants.WINDOW_WIDTH, Constants.WINDOW_HEIGHT);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Constants.BG_PRIMARY);

        // Initialize panels
        headerPanel = new HeaderPanel();
        boardPanel = createBoardPanel();
        scorePanel = new ScorePanel();
        controlPanel = createControlPanel();

        // Layout
        assembleLayout();

        // Register as listener
        controller.addListener(this);

        // Initial state render
        onGameStateChanged(controller.getGameState());
    }

    // ======================== GameListener Implementation ========================

    @Override
    public void onGameStateChanged(GameState state) {
        SwingUtilities.invokeLater(() -> {
            headerPanel.updateStatus(state);
            boardPanel.updateBoard(state);
            scorePanel.updateScores(state);

            // Show game over dialog after a short delay
            if (state.isGameOver() && !controller.isAIThinking()) {
                showGameOverDialogDelayed(state);
            }
        });
    }

    // ======================== Panel Creation ========================

    /**
     * Creates the board panel with a cell click handler.
     */
    private BoardPanel createBoardPanel() {
        return new BoardPanel(e -> {
            if (e.getSource() instanceof CellButton cell) {
                controller.handleCellClick(cell.getRow(), cell.getCol());
            }
        });
    }

    /**
     * Creates the control panel with mode/restart/new game handlers.
     */
    private ControlPanel createControlPanel() {
        return new ControlPanel(
                // Mode change handler
                e -> {
                    GameMode selectedMode = null;
                    if (e.getSource() instanceof JButton btn) {
                        String text = btn.getText();
                        for (GameMode mode : GameMode.values()) {
                            if (mode.getDisplayName().equals(text)) {
                                selectedMode = mode;
                                break;
                            }
                        }
                    }
                    if (selectedMode != null) {
                        controller.changeMode(selectedMode);
                    }
                },
                // Restart handler
                e -> controller.restartGame(),
                // New game handler
                e -> controller.newGame(controller.getGameMode())
        );
    }

    /**
     * Assembles the main layout using BoxLayout (vertical stacking).
     */
    private void assembleLayout() {
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBackground(Constants.BG_PRIMARY);

        // Add spacing and components
        mainPanel.add(headerPanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, Constants.PADDING_SM)));

        // Center the board horizontally
        JPanel boardWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        boardWrapper.setBackground(Constants.BG_PRIMARY);
        boardWrapper.add(boardPanel);
        mainPanel.add(boardWrapper);

        mainPanel.add(Box.createRigidArea(new Dimension(0, Constants.PADDING)));
        mainPanel.add(scorePanel);
        mainPanel.add(Box.createRigidArea(new Dimension(0, Constants.PADDING_SM)));
        mainPanel.add(controlPanel);

        setContentPane(mainPanel);
    }

    /**
     * Shows the game over dialog after a brief delay for visual polish.
     */
    private void showGameOverDialogDelayed(GameState state) {
        // Cancel any existing timer
        if (gameOverTimer != null && gameOverTimer.isRunning()) {
            gameOverTimer.stop();
        }

        gameOverTimer = new Timer(Constants.GAME_OVER_DELAY_MS, e -> {
            GameOverDialog dialog = new GameOverDialog(
                    this,
                    state.gameResult(),
                    // Play Again
                    evt -> controller.restartGame(),
                    // Change Mode — show a simple selector
                    evt -> showModeSelector()
            );
            dialog.setVisible(true);
        });
        gameOverTimer.setRepeats(false);
        gameOverTimer.start();
    }

    /**
     * Shows a simple dialog for selecting a new game mode.
     */
    private void showModeSelector() {
        String[] options = new String[GameMode.values().length];
        for (int i = 0; i < options.length; i++) {
            options[i] = GameMode.values()[i].getDisplayName();
        }

        // Use a styled JOptionPane
        UIManager.put("OptionPane.background", Constants.BG_SECONDARY);
        UIManager.put("Panel.background", Constants.BG_SECONDARY);
        UIManager.put("OptionPane.messageForeground", Constants.TEXT_PRIMARY);

        String selected = (String) JOptionPane.showInputDialog(
                this,
                "Select game mode:",
                "New Game",
                JOptionPane.PLAIN_MESSAGE,
                null,
                options,
                options[0]
        );

        if (selected != null) {
            for (GameMode mode : GameMode.values()) {
                if (mode.getDisplayName().equals(selected)) {
                    controller.newGame(mode);
                    break;
                }
            }
        } else {
            // User cancelled — just restart the current mode
            controller.restartGame();
        }
    }
}
