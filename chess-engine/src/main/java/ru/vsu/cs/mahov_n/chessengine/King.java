package ru.vsu.cs.mahov_n.chessengine;

/**
 * Король: на 1 клетку в любом направлении.
 */
public class King extends Piece {

    public King(Color color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position to, Board board) {
        int dx = Math.abs(to.getX() - getPosition().getX());
        int dy = Math.abs(to.getY() - getPosition().getY());
        return dx <= 1 && dy <= 1 && (dx != 0 || dy != 0);
    }

    @Override
    public boolean isPathRequired() {
        return false;
    }

    @Override
    public String getSymbol() {
        return getColor() == Color.WHITE ? "♔" : "♚";
    }
}
