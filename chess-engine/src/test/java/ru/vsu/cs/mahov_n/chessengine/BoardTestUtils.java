package ru.vsu.cs.mahov_n.chessengine;

/**
 * Вспомогательный класс для тестов: пустая доска и расстановка фигур.
 */
final class BoardTestUtils {

    static void clearBoard(Board board) {
        for (int x = 0; x < Board.SIZE; x++) {
            for (int y = 0; y < Board.SIZE; y++) {
                board.setPiece(new Position(x, y), null);
            }
        }
    }

    /** Центр доски e5 = (4, 4) для изолированных тестов фигур. */
    static Position center() {
        return Position.fromNotation("e5");
    }

    /** Ставит единственную фигуру в центр и очищает остальную доску. */
    static void placeOnlyPiece(Board board, Piece piece) {
        clearBoard(board);
        Position pos = piece.getPosition();
        board.setPiece(pos, piece);
    }
}
