# Tic-Tac-Toe Desktop Application

A production-quality Tic-Tac-Toe game built with Java 17 and Swing, demonstrating Object-Oriented Programming principles, MVC architecture, and modern software engineering practices.

## Features

- **Player vs Player Mode**: Play against a friend locally.
- **Player vs Computer (Easy)**: Play against an AI that makes random moves.
- **Player vs Computer (Hard)**: Play against an unbeatable AI powered by the Minimax algorithm with Alpha-Beta pruning.
- **Modern UI**: Dark theme utilizing FlatLaf with custom anti-aliased Graphics2D painting for X/O marks.
- **Score Tracking**: Persistent session score tracking across multiple rounds.
- **Visual Polish**: Hover effects, animated dialogs, and winning cell highlights.

## Tech Stack

- **Language**: Java 17
- **GUI Framework**: Java Swing
- **Look and Feel**: FlatLaf
- **Testing**: JUnit 5
- **Build Tool**: Maven

## Architecture

This project strictly adheres to the **Model-View-Controller (MVC)** architectural pattern. 

Key design patterns utilized:
- **Observer Pattern**: Decouples the Controller and View via the `GameListener` interface.
- **Strategy Pattern**: Encapsulates AI difficulty logic (`RandomAI`, `MinimaxAI`) under the `AIStrategy` interface.
- **Factory Method**: Instantiates the correct AI based on game mode via `AIFactory`.
- **State Object / Immutability**: The Controller passes immutable `GameState` records to the View to prevent concurrent modification issues.

For a detailed breakdown, see the [Architecture Documentation](docs/architecture.md).

## Prerequisites

- Java Development Kit (JDK) 17 or higher
- Apache Maven 3.6+

## Setup & Execution

1. **Clone the repository** (if applicable) and navigate to the project directory:
   ```bash
   cd "Tic Tac Toe"
   ```

2. **Build the project** and package it into an executable fat JAR:
   ```bash
   mvn clean package
   ```

3. **Run the application**:
   ```bash
   java -jar target/tictactoe-1.0.0.jar
   ```

## Testing

The project includes a comprehensive suite of unit tests for the business logic (Model, Utilities, AI).

To run the tests:
```bash
mvn test
```

Test coverage includes:
- `BoardTest`: Move validation, board state, deep copy functionality.
- `WinCheckerTest`: Row, column, diagonal win detection and draw scenarios.
- `MinimaxAITest`: Verifies the Hard AI makes optimal moves, blocks opponent wins, and never loses.
- `ScoreBoardTest`: Point accumulation and resetting.

## Project Structure

```text
src/
├── main/java/com/project/tictactoe/
│   ├── ai/          # AI strategies and factory
│   ├── controller/  # Game flow orchestrator and listeners
│   ├── model/       # Pure game state (Board, Player, GameState)
│   ├── util/        # Win checking logic and UI constants
│   ├── view/        # Swing GUI components and custom painting
│   └── Main.java    # Application entry point
└── test/java/com/project/tictactoe/  # Unit tests
```
