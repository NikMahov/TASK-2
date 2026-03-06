package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 2: Ладья — по вертикали и горизонтали на любое расстояние.
 */
class RookTest {

    private Board board;
    private Position center;

    @BeforeEach
    void setUp() {
        board = new Board();
        center = BoardTestUtils.center(); // e5
    }

    @Test
    void rook_fileAndRankVariousDistances_valid() {
        Rook rook = new Rook(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, rook);
        assertTrue(rook.isValidMove(Position.fromNotation("e1"), board));
        assertTrue(rook.isValidMove(Position.fromNotation("e10"), board));
        assertTrue(rook.isValidMove(Position.fromNotation("a5"), board));
        assertTrue(rook.isValidMove(Position.fromNotation("j5"), board));
    }

    @Test
    void rook_diagonal_invalid() {
        Rook rook = new Rook(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, rook);
        assertFalse(rook.isValidMove(Position.fromNotation("h8"), board));
    }
}
