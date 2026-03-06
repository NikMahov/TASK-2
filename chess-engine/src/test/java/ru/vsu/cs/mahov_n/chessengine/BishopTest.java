package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 2: Слон — движение по диагонали на любое расстояние.
 */
class BishopTest {

    private Board board;
    private Position center;

    @BeforeEach
    void setUp() {
        board = new Board();
        center = BoardTestUtils.center(); // e5
    }

    @Test
    void bishop_diagonalVariousDistances_valid() {
        Bishop bishop = new Bishop(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, bishop);
        assertTrue(bishop.isValidMove(Position.fromNotation("a1"), board));
        assertTrue(bishop.isValidMove(Position.fromNotation("b2"), board));
        assertTrue(bishop.isValidMove(Position.fromNotation("h8"), board));
        assertTrue(bishop.isValidMove(Position.fromNotation("j10"), board));
        assertTrue(bishop.isValidMove(Position.fromNotation("c3"), board));
    }

    @Test
    void bishop_straight_invalid() {
        Bishop bishop = new Bishop(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, bishop);
        assertFalse(bishop.isValidMove(Position.fromNotation("e8"), board));
        assertFalse(bishop.isValidMove(Position.fromNotation("a5"), board));
    }
}
