package com.project.tictactoe;

import com.project.tictactoe.model.Board;
import com.project.tictactoe.model.CellState;
import com.project.tictactoe.model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Board} class.
 */
@DisplayName("Board")
class BoardTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Nested
    @DisplayName("Initial State")
    class InitialState {

        @Test
        @DisplayName("should have all cells empty")
        void allCellsEmpty() {
            for (int row = 0; row < Board.SIZE; row++) {
                for (int col = 0; col < Board.SIZE; col++) {
                    assertEquals(CellState.EMPTY, board.getCell(row, col));
                }
            }
        }

        @Test
        @DisplayName("should not be full")
        void notFull() {
            assertFalse(board.isFull());
        }

        @Test
        @DisplayName("should have 9 empty cells")
        void nineEmptyCells() {
            assertEquals(9, board.getEmptyCellCount());
        }
    }

    @Nested
    @DisplayName("Making Moves")
    class MakingMoves {

        @Test
        @DisplayName("should place X mark correctly")
        void placeXMark() {
            board.makeMove(0, 0, Player.X);
            assertEquals(CellState.X, board.getCell(0, 0));
        }

        @Test
        @DisplayName("should place O mark correctly")
        void placeOMark() {
            board.makeMove(1, 1, Player.O);
            assertEquals(CellState.O, board.getCell(1, 1));
        }

        @Test
        @DisplayName("should decrease empty cell count after move")
        void decreaseEmptyCount() {
            board.makeMove(0, 0, Player.X);
            assertEquals(8, board.getEmptyCellCount());
        }

        @Test
        @DisplayName("should throw when cell is already occupied")
        void throwOnOccupiedCell() {
            board.makeMove(0, 0, Player.X);
            assertThrows(IllegalStateException.class, () -> board.makeMove(0, 0, Player.O));
        }

        @Test
        @DisplayName("should throw when coordinates are out of bounds")
        void throwOnOutOfBounds() {
            assertThrows(IllegalArgumentException.class, () -> board.makeMove(-1, 0, Player.X));
            assertThrows(IllegalArgumentException.class, () -> board.makeMove(0, 3, Player.X));
            assertThrows(IllegalArgumentException.class, () -> board.makeMove(3, 3, Player.X));
        }
    }

    @Nested
    @DisplayName("Move Validation")
    class MoveValidation {

        @Test
        @DisplayName("should allow moves to empty cells")
        void validMoveOnEmptyCell() {
            assertTrue(board.isValidMove(0, 0));
        }

        @Test
        @DisplayName("should reject moves to occupied cells")
        void invalidMoveOnOccupiedCell() {
            board.makeMove(0, 0, Player.X);
            assertFalse(board.isValidMove(0, 0));
        }

        @Test
        @DisplayName("should reject out-of-bounds coordinates")
        void invalidMoveOutOfBounds() {
            assertFalse(board.isValidMove(-1, 0));
            assertFalse(board.isValidMove(0, 3));
        }
    }

    @Nested
    @DisplayName("Board Full")
    class BoardFull {

        @Test
        @DisplayName("should be full when all cells occupied")
        void fullBoard() {
            Player[] players = {Player.X, Player.O};
            int idx = 0;
            for (int row = 0; row < Board.SIZE; row++) {
                for (int col = 0; col < Board.SIZE; col++) {
                    board.makeMove(row, col, players[idx % 2]);
                    idx++;
                }
            }
            assertTrue(board.isFull());
            assertEquals(0, board.getEmptyCellCount());
        }
    }

    @Nested
    @DisplayName("Reset")
    class Reset {

        @Test
        @DisplayName("should clear all cells")
        void clearAllCells() {
            board.makeMove(0, 0, Player.X);
            board.makeMove(1, 1, Player.O);
            board.reset();

            for (int row = 0; row < Board.SIZE; row++) {
                for (int col = 0; col < Board.SIZE; col++) {
                    assertEquals(CellState.EMPTY, board.getCell(row, col));
                }
            }
        }
    }

    @Nested
    @DisplayName("Deep Copy")
    class DeepCopy {

        @Test
        @DisplayName("should create independent copy")
        void independentCopy() {
            board.makeMove(0, 0, Player.X);
            Board copy = board.getCopy();

            // Modify original
            board.makeMove(1, 1, Player.O);

            // Copy should remain unchanged
            assertEquals(CellState.EMPTY, copy.getCell(1, 1));
            assertEquals(CellState.X, copy.getCell(0, 0));
        }
    }

    @Nested
    @DisplayName("Undo Move")
    class UndoMove {

        @Test
        @DisplayName("should revert cell to empty")
        void revertToEmpty() {
            board.makeMove(0, 0, Player.X);
            board.undoMove(0, 0);
            assertEquals(CellState.EMPTY, board.getCell(0, 0));
        }
    }
}
