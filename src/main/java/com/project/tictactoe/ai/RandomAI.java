package com.project.tictactoe.ai;

import com.project.tictactoe.model.Board;
import com.project.tictactoe.model.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Easy AI that selects moves randomly from the available empty cells.
 * <p>
 * This provides a basic opponent suitable for casual play or beginners.
 * Moves are uniformly distributed across all valid positions.
 * </p>
 */
public class RandomAI implements AIStrategy {

    private final Random random;

    /**
     * Creates a RandomAI with a new Random instance.
     */
    public RandomAI() {
        this.random = new Random();
    }

    /**
     * Creates a RandomAI with a specified Random instance (for testing).
     *
     * @param random the random number generator to use
     */
    public RandomAI(Random random) {
        this.random = random;
    }

    @Override
    public int[] getMove(Board board, Player aiPlayer) {
        List<int[]> emptyCells = getEmptyCells(board);

        if (emptyCells.isEmpty()) {
            throw new IllegalStateException("No available moves on the board");
        }

        return emptyCells.get(random.nextInt(emptyCells.size()));
    }

    @Override
    public String getDifficultyName() {
        return "Easy";
    }

    /**
     * Collects all empty cell coordinates from the board.
     *
     * @param board the board to scan
     * @return a list of [row, col] pairs for empty cells
     */
    private List<int[]> getEmptyCells(Board board) {
        List<int[]> cells = new ArrayList<>();
        for (int row = 0; row < Board.SIZE; row++) {
            for (int col = 0; col < Board.SIZE; col++) {
                if (board.isValidMove(row, col)) {
                    cells.add(new int[]{row, col});
                }
            }
        }
        return cells;
    }
}
