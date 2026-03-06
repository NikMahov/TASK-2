package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 2: Правила коня — 8 Г-образных прыжков (2+1).
 */
class KnightTest {

    private Board board;
    private Position center;

    @BeforeEach
    void setUp() {
        board = new Board();
        center = BoardTestUtils.center(); // e5 = (4,4)
    }

    @Test
    void knight_allEightMoves_valid() {
        Knight knight = new Knight(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, knight);
        // Все 8 клеток: (±2,±1) и (±1,±2)
        assertTrue(knight.isValidMove(Position.fromNotation("c4"), board)); // -2,-1
        assertTrue(knight.isValidMove(Position.fromNotation("c6"), board)); // -2,+1
        assertTrue(knight.isValidMove(Position.fromNotation("d3"), board)); // -1,-2
        assertTrue(knight.isValidMove(Position.fromNotation("d7"), board)); // -1,+2
        assertTrue(knight.isValidMove(Position.fromNotation("f3"), board)); // +1,-2
        assertTrue(knight.isValidMove(Position.fromNotation("f7"), board)); // +1,+2
        assertTrue(knight.isValidMove(Position.fromNotation("g4"), board)); // +2,-1
        assertTrue(knight.isValidMove(Position.fromNotation("g6"), board)); // +2,+1
    }

    @Test
    void knight_straightMove_invalid() {
        Knight knight = new Knight(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, knight);
        assertFalse(knight.isValidMove(Position.fromNotation("e6"), board));
    }
}
