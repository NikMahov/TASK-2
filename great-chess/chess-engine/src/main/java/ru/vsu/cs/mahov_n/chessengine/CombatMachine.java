package ru.vsu.cs.mahov_n.chessengine;

/**
 * Боевая машина: ладья + конь (ход ладьи или ход коня).
 */
public class CombatMachine extends Piece {

    public CombatMachine(Color color, Position position) {
        super(color, position);
    }

    @Override
    public boolean isValidMove(Position to, Board board) {
        return isRookMove(getPosition(), to) || isKnightMove(getPosition(), to);
    }

    private static boolean isRookMove(Position from, Position to) {
        return from.getX() == to.getX() || from.getY() == to.getY();
    }

    private static boolean isKnightMove(Position from, Position to) {
        int dx = Math.abs(to.getX() - from.getX());
        int dy = Math.abs(to.getY() - from.getY());
        return (dx == 2 && dy == 1) || (dx == 1 && dy == 2);
    }

    @Override
    public boolean isPathRequired() {
        return true; // для хода конём путь пустой (isPathClear вернёт true)
    }

    @Override
    public String getSymbol() {
        return getColor() == Color.WHITE ? "M" : "m";
    }
}
