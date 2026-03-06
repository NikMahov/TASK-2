package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 2: Король — ход на 1 клетку во все 8 сторон.
 */
class KingTest {

    private Board board;
    private Position center;

    @BeforeEach
    void setUp() {
        board = new Board();
        center = BoardTestUtils.center(); // e5
    }

    @Test
    void king_oneSquareAllDirections_valid() {
        King king = new King(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, king);
        assertTrue(king.isValidMove(Position.fromNotation("d4"), board));
        assertTrue(king.isValidMove(Position.fromNotation("d5"), board));
        assertTrue(king.isValidMove(Position.fromNotation("d6"), board));
        assertTrue(king.isValidMove(Position.fromNotation("e4"), board));
        assertTrue(king.isValidMove(Position.fromNotation("e6"), board));
        assertTrue(king.isValidMove(Position.fromNotation("f4"), board));
        assertTrue(king.isValidMove(Position.fromNotation("f5"), board));
        assertTrue(king.isValidMove(Position.fromNotation("f6"), board));
    }

    @Test
    void king_twoSquares_invalid() {
        King king = new King(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, king);
        assertFalse(king.isValidMove(Position.fromNotation("e7"), board));
    }
}
