package ru.vsu.cs.mahov_n.chessengine;

/**
 * Базовый класс фигуры. Подклассы реализуют isValidMove и при необходимости
 * переопределяют логику «путь свободен» (конь и производные не блокируются).
 */
public abstract class Piece {
    private final Color color;
    private Position position;

    public Piece(Color color, Position position) {
        this.color = color;
        this.position = position;
    }

    public Color getColor() {
        return color;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    /**
     * Проверка легальности хода с точки зрения правил фигуры (без учёта шаха).
     * Включает: форма хода и при необходимости свободность пути.
     */
    public abstract boolean isValidMove(Position to, Board board);

    /**
     * Нужно ли проверять свободность пути (для ладьи, слона, ферзя — да; для коня и производных — нет).
     */
    public abstract boolean isPathRequired();

    /**
     * Символ для отображения в консоли/UI (Unicode или буква).
     */
    public abstract String getSymbol();
}
