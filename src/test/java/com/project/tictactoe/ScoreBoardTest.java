package com.project.tictactoe;

import com.project.tictactoe.model.Player;
import com.project.tictactoe.model.ScoreBoard;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * Unit tests for the {@link ScoreBoard} class.
 */
@DisplayName("ScoreBoard")
class ScoreBoardTest {

    private ScoreBoard scoreBoard;

    @BeforeEach
    void setUp() {
        scoreBoard = new ScoreBoard();
    }

    @Nested
    @DisplayName("Initial State")
    class InitialState {
        @Test
        @DisplayName("should have zero wins and draws")
        void initialScoresZero() {
            assertEquals(0, scoreBoard.getXWins());
            assertEquals(0, scoreBoard.getOWins());
            assertEquals(0, scoreBoard.getDraws());
            assertEquals(0, scoreBoard.getTotalGames());
        }
    }

    @Nested
    @DisplayName("Recording Results")
    class RecordingResults {

        @Test
        @DisplayName("should increment X wins")
        void incrementXWins() {
            scoreBoard.recordWin(Player.X);
            assertEquals(1, scoreBoard.getXWins());
            assertEquals(0, scoreBoard.getOWins());
            assertEquals(0, scoreBoard.getDraws());
            assertEquals(1, scoreBoard.getTotalGames());
        }

        @Test
        @DisplayName("should increment O wins")
        void incrementOWins() {
            scoreBoard.recordWin(Player.O);
            scoreBoard.recordWin(Player.O);
            assertEquals(0, scoreBoard.getXWins());
            assertEquals(2, scoreBoard.getOWins());
            assertEquals(0, scoreBoard.getDraws());
            assertEquals(2, scoreBoard.getTotalGames());
        }

        @Test
        @DisplayName("should increment draws")
        void incrementDraws() {
            scoreBoard.recordDraw();
            assertEquals(0, scoreBoard.getXWins());
            assertEquals(0, scoreBoard.getOWins());
            assertEquals(1, scoreBoard.getDraws());
            assertEquals(1, scoreBoard.getTotalGames());
        }

        @Test
        @DisplayName("should throw when player is null")
        void throwOnNullPlayer() {
            assertThrows(IllegalArgumentException.class, () -> scoreBoard.recordWin(null));
        }
    }

    @Nested
    @DisplayName("Resetting")
    class Resetting {

        @Test
        @DisplayName("should clear all scores")
        void clearScores() {
            scoreBoard.recordWin(Player.X);
            scoreBoard.recordWin(Player.O);
            scoreBoard.recordDraw();

            scoreBoard.reset();

            assertEquals(0, scoreBoard.getXWins());
            assertEquals(0, scoreBoard.getOWins());
            assertEquals(0, scoreBoard.getDraws());
            assertEquals(0, scoreBoard.getTotalGames());
        }
    }
}
