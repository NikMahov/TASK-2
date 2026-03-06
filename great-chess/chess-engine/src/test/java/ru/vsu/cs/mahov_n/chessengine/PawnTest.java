package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 2: Правила пешки на пустой доске.
 * Пешка: ход на 1 клетку вперёд; взятие по диагонали; ход на 2 клетки запрещён.
 */
class PawnTest {

    private Board board;
    private Position center;

    @BeforeEach
    void setUp() {
        board = new Board();
        center = BoardTestUtils.center(); // e5
    }

    @Test
    void whitePawn_moveOneForward_isValid() {
        Pawn pawn = new Pawn(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, pawn);
        Position oneForward = Position.fromNotation("e6"); // y+1
        assertTrue(pawn.isValidMove(oneForward, board));
    }

    @Test
    void whitePawn_moveTwoForward_isInvalid() {
        Pawn pawn = new Pawn(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, pawn);
        Position twoForward = Position.fromNotation("e7");
        assertFalse(pawn.isValidMove(twoForward, board));
    }

    @Test
    void whitePawn_diagonalCapture_isValid() {
        Pawn pawn = new Pawn(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, pawn);
        Position d6 = Position.fromNotation("d6");
        board.setPiece(d6, new Pawn(Color.BLACK, d6));
        assertTrue(pawn.isValidMove(d6, board));
    }

    @Test
    void whitePawn_diagonalToEmpty_isInvalid() {
        Pawn pawn = new Pawn(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, pawn);
        assertFalse(pawn.isValidMove(Position.fromNotation("d6"), board));
    }
}
