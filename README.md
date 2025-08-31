# Simple Tic-Tac-Toe (Kotlin)

A command-line implementation of the classic Tic-Tac-Toe game written in Kotlin.

## Overview

This project implements a complete Tic-Tac-Toe game where two players take turns placing X's and O's on a 3x3 grid. The game handles input validation, win detection, and draw conditions.

## Features

- **Interactive Gameplay**: Two-player turn-based game (X starts first)
- **Input Validation**: Handles invalid coordinates and occupied cells
- **Win Detection**: Checks for horizontal, vertical, and diagonal wins
- **Draw Detection**: Identifies when the board is full with no winner
- **Visual Board**: ASCII art representation of the game board

## How to Play

1. The game displays a 3x3 grid with coordinates
2. Players take turns entering coordinates (row column) from 1 to 3
3. X always goes first, followed by O
4. Enter coordinates as two numbers separated by a space (e.g., "2 3")
5. The game ends when someone wins or the board is full (draw)

### Example Game Session

```
---------
|       |
|       |
|       |
---------
> 2 2
---------
|       |
|   X   |
|       |
---------
> 1 1
---------
| O     |
|   X   |
|       |
---------
...
```

## Project Structure

```
Simple Tic-Tac-Toe (Kotlin)/
├── task/
│   ├── src/
│   │   └── tictactoe/
│   │       └── Main.kt          # Main game implementation
│   └── test/
│       └── TicTacToeTest.java   # Test suite
├── build.gradle                 # Build configuration
└── README.md                    # This file
```

## Building and Running

This project uses Gradle as the build system:

```bash
# Build the project
./gradlew build

# Run the game
./gradlew run

# Run tests
./gradlew test
```

## Game Logic

The game implements the following core functions:

- `main()`: Game loop and player turn management
- `getInput()`: Handles user input and validation
- `drawBoard()`: Renders the current board state
- `checkStatus()`: Determines game state (win/draw/continue)
- `checkWin()`: Checks for winning combinations
- `checkValidInput()`: Validates move coordinates

## Input Validation

The game handles various input errors:

- **Invalid numbers**: "You should enter numbers!"
- **Out of range**: "Coordinates should be from 1 to 3!"
- **Occupied cell**: "This cell is occupied! Choose another one!"

## Game States

- **X wins**: Player X has three in a row
- **O wins**: Player O has three in a row  
- **Draw**: Board is full with no winner
- **Game not finished**: Game is still in progress

## Educational Context

This project was created as part of a Kotlin learning exercise from JetBrains Academy (Hyperskill). It demonstrates:

- Basic Kotlin syntax and functions
- User input handling with Scanner
- String manipulation and validation
- Game state management
- Conditional logic and loops

## Requirements

- Kotlin 1.x
- Java 8 or higher
- Gradle build system

---

*Learn more about this project at [JetBrains Academy](https://hyperskill.org/projects/123)*