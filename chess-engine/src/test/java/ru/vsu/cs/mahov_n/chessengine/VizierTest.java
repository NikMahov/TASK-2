package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 2: Визирь — ходы слона + ходы коня.
 */
class VizierTest {

    private Board board;
    private Position center;

    @BeforeEach
    void setUp() {
        board = new Board();
        center = BoardTestUtils.center(); // e5
    }

    @Test
    void vizier_bishopMoves_valid() {
        Vizier vizier = new Vizier(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, vizier);
        assertTrue(vizier.isValidMove(Position.fromNotation("a1"), board));
        assertTrue(vizier.isValidMove(Position.fromNotation("h8"), board));
    }

    @Test
    void vizier_knightMoves_valid() {
        Vizier vizier = new Vizier(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, vizier);
        assertTrue(vizier.isValidMove(Position.fromNotation("c4"), board));
        assertTrue(vizier.isValidMove(Position.fromNotation("f7"), board));
    }

    @Test
    void vizier_rookOnly_invalid() {
        Vizier vizier = new Vizier(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, vizier);
        assertFalse(vizier.isValidMove(Position.fromNotation("e8"), board));
    }
}
