package com.project.tictactoe.view;

import com.project.tictactoe.model.Board;
import com.project.tictactoe.model.CellState;
import com.project.tictactoe.model.GameState;
import com.project.tictactoe.util.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

/**
 * Panel containing the 3x3 grid of {@link CellButton} components.
 * <p>
 * Uses a GridLayout with gaps between cells. The panel handles
 * cell click delegation and updates each cell's visual state
 * based on the current {@link GameState}.
 * </p>
 */
public class BoardPanel extends JPanel {

    private final CellButton[][] cells;

    /**
     * Creates the board panel and initializes the 3x3 grid of cell buttons.
     *
     * @param cellClickListener the action listener to attach to each cell button
     */
    public BoardPanel(ActionListener cellClickListener) {
        cells = new CellButton[Board.SIZE][Board.SIZE];

        setLayout(new GridLayout(Board.SIZE, Board.SIZE, Constants.CELL_GAP, Constants.CELL_GAP));
        setBackground(Constants.BG_PRIMARY);
        setOpaque(true);

        // Create and add the 9 cell buttons
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                CellButton cell = new CellButton(row, col);
                cell.addActionListener(cellClickListener);
                cells[row][col] = cell;
                add(cell);
            }
        }

        // Set preferred size based on cell size and gaps
        int boardSize = (Constants.CELL_SIZE * Board.SIZE) + (Constants.CELL_GAP * (Board.SIZE - 1));
        setPreferredSize(new Dimension(boardSize, boardSize));
        setMaximumSize(new Dimension(boardSize, boardSize));
    }

    /**
     * Updates all cell visuals to reflect the current game state.
     *
     * @param state the current game state snapshot
     */
    public void updateBoard(GameState state) {
        Board board = state.board();

        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                CellState cellState = board.getCell(row, col);
                boolean isWinning = state.isWinningCell(row, col);
                cells[row][col].updateState(cellState, isWinning);

                // Disable all cells when game is over
                if (state.isGameOver()) {
                    cells[row][col].setEnabled(false);
                }
            }
        }
    }

    /**
     * Enables or disables all cell buttons.
     * Used to lock the board during AI thinking.
     *
     * @param enabled true to enable, false to disable
     */
    public void setCellsEnabled(boolean enabled) {
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                if (cells[row][col].isEnabled() || enabled) {
                    // Only re-enable cells that are empty
                    cells[row][col].setEnabled(enabled);
                }
            }
        }
    }
}
