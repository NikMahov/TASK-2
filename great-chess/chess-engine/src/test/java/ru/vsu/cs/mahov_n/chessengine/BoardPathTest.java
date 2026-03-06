package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 3: Механика доски — isPathClear и исключение для коня.
 */
class BoardPathTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
        BoardTestUtils.clearBoard(board);
    }

    @Test
    void isPathClear_obstacleOnPath_returnsFalse() {
        Position a1 = Position.fromNotation("a1");
        Position a3 = Position.fromNotation("a3");
        Position a5 = Position.fromNotation("a5");
        board.setPiece(a1, new Rook(Color.WHITE, a1));
        board.setPiece(a3, new Pawn(Color.BLACK, a3));
        assertFalse(board.isPathClear(a1, a5));
    }

    @Test
    void isPathClear_freePath_returnsTrue() {
        Position a1 = Position.fromNotation("a1");
        Position a5 = Position.fromNotation("a5");
        board.setPiece(a1, new Rook(Color.WHITE, a1));
        assertTrue(board.isPathClear(a1, a5));
    }

    @Test
    void isPathClear_knightJump_alwaysTrue() {
        Position e5 = BoardTestUtils.center();
        board.setPiece(e5, new Knight(Color.WHITE, e5));
        // Окружаем коня фигурами
        board.setPiece(Position.fromNotation("d4"), new Pawn(Color.BLACK, Position.fromNotation("d4")));
        board.setPiece(Position.fromNotation("d5"), new Pawn(Color.BLACK, Position.fromNotation("d5")));
        board.setPiece(Position.fromNotation("d6"), new Pawn(Color.BLACK, Position.fromNotation("d6")));
        board.setPiece(Position.fromNotation("e4"), new Pawn(Color.BLACK, Position.fromNotation("e4")));
        board.setPiece(Position.fromNotation("e6"), new Pawn(Color.BLACK, Position.fromNotation("e6")));
        board.setPiece(Position.fromNotation("f4"), new Pawn(Color.BLACK, Position.fromNotation("f4")));
        board.setPiece(Position.fromNotation("f5"), new Pawn(Color.BLACK, Position.fromNotation("f5")));
        board.setPiece(Position.fromNotation("f6"), new Pawn(Color.BLACK, Position.fromNotation("f6")));
        // Г-образный ход e5 -> g6
        assertTrue(board.isPathClear(e5, Position.fromNotation("g6")));
    }
}
