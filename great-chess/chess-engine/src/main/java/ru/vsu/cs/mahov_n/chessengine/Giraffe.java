package ru.vsu.cs.mahov_n.chessengine;

/**
 * Жираф: ферзь + конь (ход ферзя или ход коня).
 */
public class Giraffe extends Piece {

    public Giraffe(Color color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position to, Board board) {
        return isQueenMove(getPosition(), to) || isKnightMove(getPosition(), to);
    }

    private static boolean isQueenMove(Position from, Position to) {
        return from.getX() == to.getX() || from.getY() == to.getY()
            || Math.abs(to.getX() - from.getX()) == Math.abs(to.getY() - from.getY());
    }

    private static boolean isKnightMove(Position from, Position to) {
        int dx = Math.abs(to.getX() - from.getX());
        int dy = Math.abs(to.getY() - from.getY());
        return (dx == 2 && dy == 1) || (dx == 1 && dy == 2);
    }

    @Override
    public boolean isPathRequired() {
        return true;
    }

    @Override
    public String getSymbol() {
        return getColor() == Color.WHITE ? "G" : "g";
    }
}
