package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 2: Ферзь — ладья + слон (вертикаль, горизонталь, диагональ).
 */
class QueenTest {

    private Board board;
    private Position center;

    @BeforeEach
    void setUp() {
        board = new Board();
        center = BoardTestUtils.center(); // e5
    }

    @Test
    void queen_rookStyleMoves_valid() {
        Queen queen = new Queen(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, queen);
        assertTrue(queen.isValidMove(Position.fromNotation("e1"), board));
        assertTrue(queen.isValidMove(Position.fromNotation("a5"), board));
    }

    @Test
    void queen_bishopStyleMoves_valid() {
        Queen queen = new Queen(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, queen);
        assertTrue(queen.isValidMove(Position.fromNotation("a1"), board));
        assertTrue(queen.isValidMove(Position.fromNotation("h8"), board));
    }

    @Test
    void queen_knightMove_invalid() {
        Queen queen = new Queen(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, queen);
        assertFalse(queen.isValidMove(Position.fromNotation("f7"), board));
    }
}
