package com.project.tictactoe;

import com.project.tictactoe.ai.MinimaxAI;
import com.project.tictactoe.model.Board;
import com.project.tictactoe.model.Player;
import com.project.tictactoe.util.WinChecker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.RepeatedTest;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link MinimaxAI} class.
 * Verifies that the AI is unbeatable and makes optimal decisions.
 */
@DisplayName("MinimaxAI")
class MinimaxAITest {

    private MinimaxAI ai;
    private Board board;

    @BeforeEach
    void setUp() {
        ai = new MinimaxAI();
        board = new Board();
    }

    @Test
    @DisplayName("should return a valid move on empty board")
    void validMoveOnEmptyBoard() {
        int[] move = ai.getMove(board, Player.O);
        assertNotNull(move);
        assertEquals(2, move.length);
        assertTrue(board.isValidMove(move[0], move[1]));
    }

    @Test
    @DisplayName("should take winning move when available")
    void takeWinningMove() {
        // O has two in a row, should complete the win
        // O O _
        // X X _
        // _ _ _
        board.makeMove(0, 0, Player.O);
        board.makeMove(0, 1, Player.O);
        board.makeMove(1, 0, Player.X);
        board.makeMove(1, 1, Player.X);

        int[] move = ai.getMove(board, Player.O);
        assertEquals(0, move[0]);
        assertEquals(2, move[1]);
    }

    @Test
    @DisplayName("should block opponent's winning move")
    void blockOpponentWin() {
        // X X _
        // O _ _
        // _ _ _
        board.makeMove(0, 0, Player.X);
        board.makeMove(0, 1, Player.X);
        board.makeMove(1, 0, Player.O);

        int[] move = ai.getMove(board, Player.O);
        // AI should block at (0, 2)
        assertEquals(0, move[0]);
        assertEquals(2, move[1]);
    }

    @Test
    @DisplayName("should prefer winning over blocking")
    void preferWinOverBlock() {
        // O O _   ← O can win here
        // X X _   ← X would also win here
        // _ _ _
        board.makeMove(0, 0, Player.O);
        board.makeMove(0, 1, Player.O);
        board.makeMove(1, 0, Player.X);
        board.makeMove(1, 1, Player.X);

        int[] move = ai.getMove(board, Player.O);
        // Should take the win at (0, 2), not block at (1, 2)
        assertEquals(0, move[0]);
        assertEquals(2, move[1]);
    }

    @RepeatedTest(5)
    @DisplayName("should never lose a game (played as O against random X)")
    void neverLoses() {
        // Simulate a game where X plays randomly and O uses minimax
        java.util.Random random = new java.util.Random();
        Player current = Player.X;

        while (!board.isFull()) {
            if (current == Player.O) {
                int[] move = ai.getMove(board, Player.O);
                board.makeMove(move[0], move[1], Player.O);
            } else {
                // Random move for X
                java.util.List<int[]> emptyCells = new java.util.ArrayList<>();
                for (int r = 0; r < Board.SIZE; r++) {
                    for (int c = 0; c < Board.SIZE; c++) {
                        if (board.isValidMove(r, c)) {
                            emptyCells.add(new int[]{r, c});
                        }
                    }
                }
                if (emptyCells.isEmpty()) break;
                int[] move = emptyCells.get(random.nextInt(emptyCells.size()));
                board.makeMove(move[0], move[1], Player.X);
            }

            // Check if someone won
            if (WinChecker.hasPlayerWon(board, Player.X)) {
                fail("Minimax AI should never lose to random moves");
                return;
            }
            if (WinChecker.hasPlayerWon(board, Player.O)) {
                return; // AI won — success
            }

            current = current.opponent();
        }

        // Draw is also acceptable
        assertFalse(WinChecker.hasPlayerWon(board, Player.X),
                "Minimax AI should never lose");
    }

    @Test
    @DisplayName("should handle single remaining cell")
    void singleRemainingCell() {
        // Fill board leaving only (2, 2) empty
        // X O X
        // O X O
        // O X _
        board.makeMove(0, 0, Player.X);
        board.makeMove(0, 1, Player.O);
        board.makeMove(0, 2, Player.X);
        board.makeMove(1, 0, Player.O);
        board.makeMove(1, 1, Player.X);
        board.makeMove(1, 2, Player.O);
        board.makeMove(2, 0, Player.O);
        board.makeMove(2, 1, Player.X);

        int[] move = ai.getMove(board, Player.X);
        assertEquals(2, move[0]);
        assertEquals(2, move[1]);
    }
}
