package com.project.tictactoe;

import com.project.tictactoe.model.Board;
import com.project.tictactoe.model.GameResult;
import com.project.tictactoe.model.Player;
import com.project.tictactoe.util.WinChecker;
import com.project.tictactoe.util.WinChecker.WinCheckResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link WinChecker} utility class.
 */
@DisplayName("WinChecker")
class WinCheckerTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
    }

    @Nested
    @DisplayName("Row Wins")
    class RowWins {

        @Test
        @DisplayName("X wins on top row")
        void xWinsTopRow() {
            board.makeMove(0, 0, Player.X);
            board.makeMove(0, 1, Player.X);
            board.makeMove(0, 2, Player.X);

            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.X_WINS, result.result());
            assertEquals(3, result.winningCells().size());
        }

        @Test
        @DisplayName("O wins on middle row")
        void oWinsMiddleRow() {
            board.makeMove(1, 0, Player.O);
            board.makeMove(1, 1, Player.O);
            board.makeMove(1, 2, Player.O);

            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.O_WINS, result.result());
        }

        @Test
        @DisplayName("X wins on bottom row")
        void xWinsBottomRow() {
            board.makeMove(2, 0, Player.X);
            board.makeMove(2, 1, Player.X);
            board.makeMove(2, 2, Player.X);

            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.X_WINS, result.result());
        }
    }

    @Nested
    @DisplayName("Column Wins")
    class ColumnWins {

        @Test
        @DisplayName("X wins on left column")
        void xWinsLeftColumn() {
            board.makeMove(0, 0, Player.X);
            board.makeMove(1, 0, Player.X);
            board.makeMove(2, 0, Player.X);

            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.X_WINS, result.result());
        }

        @Test
        @DisplayName("O wins on center column")
        void oWinsCenterColumn() {
            board.makeMove(0, 1, Player.O);
            board.makeMove(1, 1, Player.O);
            board.makeMove(2, 1, Player.O);

            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.O_WINS, result.result());
        }
    }

    @Nested
    @DisplayName("Diagonal Wins")
    class DiagonalWins {

        @Test
        @DisplayName("X wins on main diagonal")
        void xWinsMainDiagonal() {
            board.makeMove(0, 0, Player.X);
            board.makeMove(1, 1, Player.X);
            board.makeMove(2, 2, Player.X);

            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.X_WINS, result.result());
            assertEquals(3, result.winningCells().size());
        }

        @Test
        @DisplayName("O wins on anti-diagonal")
        void oWinsAntiDiagonal() {
            board.makeMove(0, 2, Player.O);
            board.makeMove(1, 1, Player.O);
            board.makeMove(2, 0, Player.O);

            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.O_WINS, result.result());
        }
    }

    @Nested
    @DisplayName("Draw")
    class Draw {

        @Test
        @DisplayName("should detect draw when board is full with no winner")
        void detectDraw() {
            // X O X
            // X X O
            // O X O
            board.makeMove(0, 0, Player.X);
            board.makeMove(0, 1, Player.O);
            board.makeMove(0, 2, Player.X);
            board.makeMove(1, 0, Player.X);
            board.makeMove(1, 1, Player.X);
            board.makeMove(1, 2, Player.O);
            board.makeMove(2, 0, Player.O);
            board.makeMove(2, 1, Player.X);
            board.makeMove(2, 2, Player.O);

            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.DRAW, result.result());
            assertTrue(result.winningCells().isEmpty());
        }
    }

    @Nested
    @DisplayName("In Progress")
    class InProgress {

        @Test
        @DisplayName("should report in-progress for empty board")
        void emptyBoard() {
            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.IN_PROGRESS, result.result());
        }

        @Test
        @DisplayName("should report in-progress for partial board")
        void partialBoard() {
            board.makeMove(0, 0, Player.X);
            board.makeMove(1, 1, Player.O);

            WinCheckResult result = WinChecker.checkWin(board);
            assertEquals(GameResult.IN_PROGRESS, result.result());
        }
    }

    @Nested
    @DisplayName("hasPlayerWon")
    class HasPlayerWon {

        @Test
        @DisplayName("should return true for winning player")
        void winningPlayer() {
            board.makeMove(0, 0, Player.X);
            board.makeMove(0, 1, Player.X);
            board.makeMove(0, 2, Player.X);

            assertTrue(WinChecker.hasPlayerWon(board, Player.X));
            assertFalse(WinChecker.hasPlayerWon(board, Player.O));
        }
    }
}
