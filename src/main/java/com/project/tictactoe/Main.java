package com.project.tictactoe;

import com.formdev.flatlaf.FlatDarkLaf;
import com.project.tictactoe.controller.GameController;
import com.project.tictactoe.view.MainFrame;

import javax.swing.*;
import java.awt.*;

/**
 * Application entry point for the Tic-Tac-Toe game.
 * <p>
 * Configures the FlatLaf dark look-and-feel for a modern appearance,
 * initializes the MVC components, and launches the main window
 * on the Event Dispatch Thread (EDT).
 * </p>
 */
public class Main {

    /**
     * Application entry point.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        // Configure the look and feel before creating any Swing components
        configureLookAndFeel();

        // Launch the application on the EDT
        SwingUtilities.invokeLater(() -> {
            try {
                GameController controller = new GameController();
                MainFrame mainFrame = new MainFrame(controller);
                mainFrame.setVisible(true);
            } catch (Exception e) {
                handleFatalError(e);
            }
        });
    }

    /**
     * Sets up the FlatLaf dark look-and-feel with custom overrides.
     */
    private static void configureLookAndFeel() {
        try {
            // Set FlatLaf Dark theme
            FlatDarkLaf.setup();

            // Override specific defaults for our design
            UIManager.put("Button.arc", 12);
            UIManager.put("Component.arc", 12);
            UIManager.put("TextComponent.arc", 12);
            UIManager.put("ScrollBar.thumbArc", 999);
            UIManager.put("ScrollBar.trackArc", 999);

            // Use anti-aliased text rendering
            System.setProperty("awt.useSystemAAFontSettings", "on");
            System.setProperty("swing.aatext", "true");

        } catch (Exception e) {
            System.err.println("Failed to set FlatLaf look-and-feel, falling back to system default.");
            e.printStackTrace();
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ex) {
                // If even the fallback fails, continue with the default L&F
                System.err.println("Failed to set system look-and-feel. Using default.");
            }
        }
    }

    /**
     * Handles a fatal error by showing a dialog and exiting.
     */
    private static void handleFatalError(Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(
                null,
                "A fatal error occurred:\n" + e.getMessage(),
                "Tic Tac Toe - Error",
                JOptionPane.ERROR_MESSAGE
        );
        System.exit(1);
    }
}
