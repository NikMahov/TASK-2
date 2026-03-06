package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 3: Взятие и Friendly Fire — isLegalMove.
 */
class BoardLegalMoveTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
        BoardTestUtils.clearBoard(board);
        board.setCurrentTurn(Color.WHITE);
    }

    @Test
    void isLegalMove_friendlyFire_returnsFalse() {
        Position e5 = BoardTestUtils.center();
        Position e6 = Position.fromNotation("e6");
        board.setPiece(e5, new Rook(Color.WHITE, e5));
        board.setPiece(e6, new Pawn(Color.WHITE, e6));
        assertFalse(board.isLegalMove(e5, e6));
    }

    @Test
    void isLegalMove_captureOpponent_returnsTrue() {
        Position e5 = BoardTestUtils.center();
        Position e6 = Position.fromNotation("e6");
        board.setPiece(e5, new Rook(Color.WHITE, e5));
        board.setPiece(e6, new Pawn(Color.BLACK, e6));
        assertTrue(board.isLegalMove(e5, e6));
    }
}
