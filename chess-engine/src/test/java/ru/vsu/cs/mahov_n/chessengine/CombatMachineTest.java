package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 2: Боевая машина — ходы ладьи И ходы коня.
 */
class CombatMachineTest {

    private Board board;
    private Position center;

    @BeforeEach
    void setUp() {
        board = new Board();
        center = BoardTestUtils.center(); // e5
    }

    @Test
    void combatMachine_rookMoves_valid() {
        CombatMachine piece = new CombatMachine(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, piece);
        assertTrue(piece.isValidMove(Position.fromNotation("e1"), board));
        assertTrue(piece.isValidMove(Position.fromNotation("a5"), board));
    }

    @Test
    void combatMachine_knightMoves_valid() {
        CombatMachine piece = new CombatMachine(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, piece);
        assertTrue(piece.isValidMove(Position.fromNotation("c4"), board));
        assertTrue(piece.isValidMove(Position.fromNotation("g6"), board));
    }

    @Test
    void combatMachine_bishopOnly_invalid() {
        CombatMachine piece = new CombatMachine(Color.WHITE, center);
        BoardTestUtils.placeOnlyPiece(board, piece);
        // Диагональ без ладейного/конского хода — не разрешена
        assertFalse(piece.isValidMove(Position.fromNotation("h8"), board));
    }
}
