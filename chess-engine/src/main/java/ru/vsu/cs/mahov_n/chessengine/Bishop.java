package ru.vsu.cs.mahov_n.chessengine;

/**
 * Слон: движение по диагонали на любое расстояние.
 */
public class Bishop extends Piece {

    public Bishop(Color color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position to, Board board) {
        return isBishopMove(getPosition(), to);
    }

    static boolean isBishopMove(Position from, Position to) {
        return Math.abs(to.getX() - from.getX()) == Math.abs(to.getY() - from.getY());
    }

    @Override
    public boolean isPathRequired() {
        return true;
    }

    @Override
    public String getSymbol() {
        return getColor() == Color.WHITE ? "♗" : "♝";
    }
}
