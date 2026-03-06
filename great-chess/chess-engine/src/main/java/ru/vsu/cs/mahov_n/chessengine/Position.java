package ru.vsu.cs.mahov_n.chessengine;

/**
 * Координата клетки на доске 10x10.
 * x — столбец (0 = a, 9 = j), y — ряд (0 = 1-я горизонталь, 9 = 10-я).
 */
public class Position {
    private final int x;
    private final int y;

    public Position(int x, int y) {
        if (x < 0 || x > 9 || y < 0 || y > 9) {
            throw new IllegalArgumentException("Coordinates must be in range 0-9, got (" + x + ", " + y + ")");
        }
        this.x = x;
        this.y = y;
    }

    /**
     * Парсинг из нотации типа "a1" .. "j10".
     */
    public static Position fromNotation(String notation) {
        if (notation == null || notation.length() < 2 || notation.length() > 3) {
            throw new IllegalArgumentException("Invalid notation: " + notation);
        }
        int col = notation.charAt(0) - 'a';
        int row = Integer.parseInt(notation.substring(1)) - 1;
        if (col < 0 || col > 9 || row < 0 || row > 9) {
            throw new IllegalArgumentException("Out of board: " + notation);
        }
        return new Position(col, row);
    }

    public int getX() { return x; }
    public int getY() { return y; }

    public String toNotation() {
        return String.valueOf((char) ('a' + x)) + (y + 1);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return x == position.x && y == position.y;
    }

    @Override
    public int hashCode() {
        return 31 * x + y;
    }

    @Override
    public String toString() {
        return toNotation();
    }
}
