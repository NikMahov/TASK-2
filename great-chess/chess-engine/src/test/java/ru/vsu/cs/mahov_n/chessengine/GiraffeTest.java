package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 2: Жираф — ходы ферзя + ходы коня.
 */
class GiraffeTest {

    private Board board;
    private Position center;

    @BeforeEach
    void setUp() {
        board = new Board();
        center = BoardTestUtils.center(); // e5
    }

    @Test
    void giraffe_queenMoves_valid() {
        Giraffe giraffe = new Giraffe(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, giraffe);
        assertTrue(giraffe.isValidMove(Position.fromNotation("e1"), board));
        assertTrue(giraffe.isValidMove(Position.fromNotation("a5"), board));
        assertTrue(giraffe.isValidMove(Position.fromNotation("a1"), board));
    }

    @Test
    void giraffe_knightMoves_valid() {
        Giraffe giraffe = new Giraffe(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, giraffe);
        assertTrue(giraffe.isValidMove(Position.fromNotation("c4"), board));
        assertTrue(giraffe.isValidMove(Position.fromNotation("g6"), board));
    }
}
