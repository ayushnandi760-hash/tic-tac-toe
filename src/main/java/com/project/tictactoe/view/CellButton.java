package com.project.tictactoe.view;

import com.project.tictactoe.model.CellState;
import com.project.tictactoe.util.Constants;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Line2D;
import java.awt.geom.RoundRectangle2D;

/**
 * Custom-painted button representing a single cell on the Tic-Tac-Toe board.
 * <p>
 * Renders X and O marks using anti-aliased {@link Graphics2D} shapes
 * rather than text characters, giving a premium hand-drawn appearance.
 * Includes hover effects and winning cell highlighting.
 * </p>
 */
public class CellButton extends JButton {

    private CellState state = CellState.EMPTY;
    private boolean isWinningCell = false;
    private boolean isHovered = false;
    private final int row;
    private final int col;

    /**
     * Creates a new CellButton at the specified board position.
     *
     * @param row the row index (0-2)
     * @param col the column index (0-2)
     */
    public CellButton(int row, int col) {
        this.row = row;
        this.col = col;

        setPreferredSize(new Dimension(Constants.CELL_SIZE, Constants.CELL_SIZE));
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
        setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effect listeners
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                if (state.isEmpty() && isEnabled()) {
                    isHovered = true;
                    repaint();
                }
            }

            @Override
            public void mouseExited(MouseEvent e) {
                isHovered = false;
                repaint();
            }
        });
    }

    /**
     * Updates the visual state of this cell.
     *
     * @param state        the new cell state
     * @param isWinning    whether this cell is part of the winning line
     */
    public void updateState(CellState state, boolean isWinning) {
        this.state = state;
        this.isWinningCell = isWinning;
        this.isHovered = false;
        setEnabled(state.isEmpty());
        setCursor(state.isEmpty() ? new Cursor(Cursor.HAND_CURSOR) : Cursor.getDefaultCursor());
        repaint();
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);

        int w = getWidth();
        int h = getHeight();

        // Draw cell background
        drawCellBackground(g2, w, h);

        // Draw mark (X or O)
        if (!state.isEmpty()) {
            drawMark(g2, w, h);
        }

        g2.dispose();
    }

    /**
     * Draws the rounded rectangle background of the cell.
     */
    private void drawCellBackground(Graphics2D g2, int w, int h) {
        Color bgColor;

        if (isWinningCell) {
            bgColor = Constants.COLOR_WIN_BG;
        } else if (isHovered && state.isEmpty()) {
            bgColor = Constants.BG_TERTIARY;
        } else {
            bgColor = Constants.BG_SECONDARY;
        }

        RoundRectangle2D rect = new RoundRectangle2D.Float(
                2, 2, w - 4, h - 4,
                Constants.CORNER_RADIUS, Constants.CORNER_RADIUS
        );

        g2.setColor(bgColor);
        g2.fill(rect);

        // Draw winning cell border
        if (isWinningCell) {
            g2.setColor(Constants.COLOR_WIN);
            g2.setStroke(new BasicStroke(2.5f));
            g2.draw(rect);
        }
    }

    /**
     * Draws the X or O mark centered within the cell.
     */
    private void drawMark(Graphics2D g2, int w, int h) {
        int padding = 32;
        int x1 = padding;
        int y1 = padding;
        int x2 = w - padding;
        int y2 = h - padding;

        float strokeWidth = Constants.MARK_STROKE_WIDTH;

        if (state == CellState.X) {
            drawX(g2, x1, y1, x2, y2, strokeWidth);
        } else if (state == CellState.O) {
            drawO(g2, x1, y1, x2, y2, strokeWidth);
        }
    }

    /**
     * Draws an X mark as two crossed lines with rounded caps.
     */
    private void drawX(Graphics2D g2, int x1, int y1, int x2, int y2, float strokeWidth) {
        Color color = isWinningCell ? Constants.COLOR_WIN : Constants.COLOR_X;
        g2.setColor(color);
        g2.setStroke(new BasicStroke(strokeWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        // Draw the two diagonal lines
        g2.draw(new Line2D.Float(x1, y1, x2, y2));
        g2.draw(new Line2D.Float(x2, y1, x1, y2));
    }

    /**
     * Draws an O mark as a circle (ellipse) with a thick stroke.
     */
    private void drawO(Graphics2D g2, int x1, int y1, int x2, int y2, float strokeWidth) {
        Color color = isWinningCell ? Constants.COLOR_WIN : Constants.COLOR_O;
        g2.setColor(color);
        g2.setStroke(new BasicStroke(strokeWidth, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        int ovalX = x1 + 2;
        int ovalY = y1 + 2;
        int ovalW = (x2 - x1) - 4;
        int ovalH = (y2 - y1) - 4;

        g2.drawOval(ovalX, ovalY, ovalW, ovalH);
    }
}
