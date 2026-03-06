package ru.vsu.cs.mahov_n.chessengine;

/**
 * Пешка: на 1 клетку вперёд, взятие по диагонали. Превращение в ферзя на последней горизонтали.
 */
public class Pawn extends Piece {

    public Pawn(Color color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position to, Board board) {
        int dx = to.getX() - getPosition().getX();
        int dy = to.getY() - getPosition().getY();
        int step = getColor() == Color.WHITE ? 1 : -1;
        Piece target = board.getPiece(to);

        if (dx == 0) {
            // Ход вперёд на 1 клетку
            if (dy != step) return false;
            return target == null;
        }
        if (Math.abs(dx) == 1 && dy == step) {
            return target != null && target.getColor() != getColor();
        }
        return false;
    }

    @Override
    public boolean isPathRequired() {
        return false;
    }

    @Override
    public String getSymbol() {
        return getColor() == Color.WHITE ? "♙" : "♟";
    }

    public boolean isOnLastRank() {
        return (getColor() == Color.WHITE && getPosition().getY() == Board.SIZE - 1)
            || (getColor() == Color.BLACK && getPosition().getY() == 0);
    }
}
