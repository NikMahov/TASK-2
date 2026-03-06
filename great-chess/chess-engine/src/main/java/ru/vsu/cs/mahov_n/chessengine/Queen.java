package ru.vsu.cs.mahov_n.chessengine;

/**
 * Ферзь (Генерал): ладья + слон.
 */
public class Queen extends Piece {

    public Queen(Color color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position to, Board board) {
        return isRookMove(getPosition(), to) || isBishopMove(getPosition(), to);
    }

    private static boolean isRookMove(Position from, Position to) {
        return from.getX() == to.getX() || from.getY() == to.getY();
    }

    private static boolean isBishopMove(Position from, Position to) {
        return Math.abs(to.getX() - from.getX()) == Math.abs(to.getY() - from.getY());
    }

    @Override
    public boolean isPathRequired() {
        return true;
    }

    @Override
    public String getSymbol() {
        return getColor() == Color.WHITE ? "♕" : "♛";
    }
}
