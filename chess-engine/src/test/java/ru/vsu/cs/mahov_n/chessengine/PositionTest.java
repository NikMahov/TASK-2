package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 1: Тестирование базовой сущности Position.
 */
class PositionTest {

    @Test
    void successfulCreation() {
        Position p = new Position(0, 0);
        assertEquals(0, p.getX());
        assertEquals(0, p.getY());
    }

    @Test
    void boundariesNegativeXThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Position(-1, 5));
    }

    @Test
    void boundariesOutOfBoardThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Position(10, 10));
    }

    @Test
    void fromNotation_a1_returnsZeroZero() {
        Position p = Position.fromNotation("a1");
        assertEquals(0, p.getX());
        assertEquals(0, p.getY());
    }

    @Test
    void fromNotation_j10_returnsNineNine() {
        Position p = Position.fromNotation("j10");
        assertEquals(9, p.getX());
        assertEquals(9, p.getY());
    }

    @Test
    void equals_sameCoordinates_returnsTrue() {
        assertTrue(new Position(2, 2).equals(new Position(2, 2)));
    }

    @Test
    void equals_differentCoordinates_returnsFalse() {
        assertFalse(new Position(2, 2).equals(new Position(2, 3)));
    }

    @Test
    void hashCode_samePosition_sameHash() {
        assertEquals(new Position(2, 2).hashCode(), new Position(2, 2).hashCode());
    }
}
