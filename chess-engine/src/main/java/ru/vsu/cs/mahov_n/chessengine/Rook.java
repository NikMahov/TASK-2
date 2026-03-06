package ru.vsu.cs.mahov_n.chessengine;

/**
 * Ладья: движение по горизонтали или вертикали.
 */
public class Rook extends Piece {

    public Rook(Color color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position to, Board board) {
        return isRookMove(getPosition(), to);
    }

    static boolean isRookMove(Position from, Position to) {
        return from.getX() == to.getX() || from.getY() == to.getY();
    }

    @Override
    public boolean isPathRequired() {
        return true;
    }

    @Override
    public String getSymbol() {
        return getColor() == Color.WHITE ? "♖" : "♜";
    }
}
