# Tic-Tac-Toe Architecture

This project is structured around the **Model-View-Controller (MVC)** architectural pattern to ensure a clear separation of concerns, scalability, and testability.

## System Overview

```mermaid
graph TD
    A["Main.java"] -->|Initializes| B["GameController"]
    B -->|Owns| C["Board (Model)"]
    B -->|Owns| D["ScoreBoard (Model)"]
    B -->|Uses| E["WinChecker (Util)"]
    B -->|Uses| F["AIFactory → AIStrategy"]
    B -->|Notifies| G["GameListener"]
    G -->|Implemented by| H["MainFrame (View)"]
    H -->|Contains| I["BoardPanel"]
    H -->|Contains| J["HeaderPanel"]
    H -->|Contains| K["ScorePanel"]
    H -->|Contains| L["ControlPanel"]
    I -->|Contains| M["CellButton ×9"]
    
    style A fill:#6366f1,color:#fff
    style B fill:#8b5cf6,color:#fff
    style C fill:#10b981,color:#fff
    style D fill:#10b981,color:#fff
    style E fill:#f59e0b,color:#fff
    style F fill:#ef4444,color:#fff
    style H fill:#3b82f6,color:#fff
```

## Layer Responsibilities

### 1. Model Layer
The Model layer represents the pure game state and business logic. It has zero knowledge of the UI or Swing components.
*   **`Board`**: Manages the 3x3 grid of `CellState`. Provides methods to make moves, undo moves (for AI), validate moves, and create deep copies.
*   **`ScoreBoard`**: Tracks cumulative wins for X, O, and draws across multiple rounds.
*   **`GameState`**: An **immutable record** that captures a snapshot of the game. This ensures the View can safely read the state without risk of modifying it or encountering concurrency issues.
*   **Enums**: `Player`, `CellState`, `GameMode`, `GameResult` define domain constraints.

### 2. Controller Layer
The Controller acts as the orchestrator between the Model and View.
*   **`GameController`**: Receives inputs from the view (e.g., cell clicks, mode changes). It validates moves, updates the board, invokes the AI (if applicable), and checks for win conditions.
*   **`GameListener`**: An interface used to implement the **Observer Pattern**. The View registers as a listener, and the Controller notifies it whenever the state changes.

### 3. View Layer
The View layer is responsible for rendering the UI and capturing user interactions. It is built using Java Swing with FlatLaf for a modern look.
*   **`MainFrame`**: The primary window. It implements `GameListener` and delegates state updates to its child panels.
*   **`CellButton`**: A heavily customized `JButton` that uses Java 2D Graphics (`Graphics2D`) to draw anti-aliased X and O shapes, rather than relying on text fonts.
*   **Panels**: `BoardPanel`, `HeaderPanel`, `ScorePanel`, `ControlPanel` break down the UI into logical, manageable components.

### 4. AI Layer
The AI is decoupled from the main game logic using the **Strategy Pattern**.
*   **`AIStrategy`**: Interface defining the contract for move generation.
*   **`RandomAI`**: Implements Easy mode by picking a random valid cell.
*   **`MinimaxAI`**: Implements Hard mode using the Minimax algorithm with Alpha-Beta pruning, ensuring it never loses.
*   **`AIFactory`**: Follows the **Factory Method Pattern** to instantiate the correct AI based on the selected `GameMode`.

### 5. Utility Layer
Contains stateless helper classes and constants.
*   **`WinChecker`**: Evaluates the board against all 8 possible winning lines. Extracted from the board to keep the model thin.
*   **`Constants`**: Centralizes all design tokens (colors, fonts, dimensions) ensuring a consistent theme and making future re-theming trivial.

## Design Patterns Used

1.  **Model-View-Controller (MVC)**: Foundational architecture.
2.  **Observer Pattern**: `GameListener` allows the Controller to push state updates to the View without tight coupling.
3.  **Strategy Pattern**: `AIStrategy` enables swapping difficulty levels at runtime.
4.  **Factory Method Pattern**: `AIFactory` encapsulates AI instantiation logic.
5.  **State Pattern / Immutability**: `GameState` record provides thread-safe, read-only snapshots to the view.
