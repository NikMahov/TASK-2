package ru.vsu.cs.mahov_n.chessengine;

import java.util.ArrayList;
import java.util.List;

/**
 * Доска 10x10. Координаты: [x][y], x — столбец (a–j), y — ряд (1–10).
 */
public class Board {
    public static final int SIZE = 10;
    private final Piece[][] grid = new Piece[SIZE][SIZE];
    private Color currentTurn = Color.WHITE;
    private GameState gameState = GameState.IN_PROGRESS;
    private Position lastMoveFrom = null;
    private Position lastMoveTo = null;
    private String lastMoveNotation = null;

    public Board() {
        initStartingPosition();
    }

    public Piece getPiece(Position pos) {
        return grid[pos.getX()][pos.getY()];
    }

    public Piece getPiece(int x, int y) {
        if (x < 0 || x >= SIZE || y < 0 || y >= SIZE) return null;
        return grid[x][y];
    }

    public void setPiece(Position pos, Piece piece) {
        grid[pos.getX()][pos.getY()] = piece;
        if (piece != null) {
            piece.setPosition(pos);
        }
    }

    public Color getCurrentTurn() {
        return currentTurn;
    }

    /**
     * Установить очередь хода (для тестов и загрузки позиций).
     */
    public void setCurrentTurn(Color color) {
        this.currentTurn = color;
    }

    public GameState getGameState() {
        return gameState;
    }

    /**
     * Проверка, свободен ли путь от from до to (не считая конечную клетку).
     * Для Г-образных прыжков всегда возвращает true.
     */
    public boolean isPathClear(Position from, Position to) {
        int absDx = Math.abs(to.getX() - from.getX());
        int absDy = Math.abs(to.getY() - from.getY());

        // Если это Г-образный прыжок (как у коня), путь свободен
        if ((absDx == 2 && absDy == 1) || (absDx == 1 && absDy == 2)) {
            return true;
        }

        int dx = Integer.compare(to.getX(), from.getX());
        int dy = Integer.compare(to.getY(), from.getY());
        int x = from.getX() + dx;
        int y = from.getY() + dy;

        while (x != to.getX() || y != to.getY()) {
            if (getPiece(x, y) != null) return false;
            x += dx;
            y += dy;
        }
        return true;
    }

    /**
     * Перемещение фигуры. Не проверяет легальность — это делает Game или вызывающий код.
     */
    public void movePiece(Position from, Position to) {
        Piece piece = getPiece(from);
        if (piece == null) return;
        lastMoveFrom = from;
        lastMoveTo = to;
        String letter = getNotationLetter(piece);
        lastMoveNotation = (letter.isEmpty() ? "" : letter + " ") + from.toNotation() + "-" + to.toNotation();
        setPiece(from, null);
        Piece target = getPiece(to);
        setPiece(to, piece);
        piece.setPosition(to);
        if (piece instanceof Pawn && ((Pawn) piece).isOnLastRank()) {
            promotePawn(to, new Queen(piece.getColor(), to));
        }
        currentTurn = currentTurn == Color.WHITE ? Color.BLACK : Color.WHITE;
        updateGameState();
    }

    private static String getNotationLetter(Piece piece) {
        if (piece instanceof Pawn) return "";
        if (piece instanceof Knight) return "N";
        if (piece instanceof Bishop) return "B";
        if (piece instanceof Rook) return "R";
        if (piece instanceof Queen) return "Q";
        if (piece instanceof King) return "K";
        if (piece instanceof Vizier) return "V";
        if (piece instanceof Giraffe) return "G";
        if (piece instanceof CombatMachine) return "C";
        return "";
    }

    /**
     * Выполнить ход с проверкой легальности. Возвращает true, если ход выполнен.
     */
    public boolean tryMove(Position from, Position to) {
        List<Position> legal = getLegalMoves(from);
        if (!legal.contains(to)) return false;
        movePiece(from, to);
        return true;
    }

    /**
     * Список легальных полей для фигуры в позиции from (с учётом шаха и блокировок).
     */
    public List<Position> getLegalMoves(Position from) {
        Piece piece = getPiece(from);
        if (piece == null || piece.getColor() != currentTurn) return List.of();
        List<Position> result = new ArrayList<>();
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                Position to = new Position(x, y);
                if (isLegalMove(from, to)) result.add(to);
            }
        }
        return result;
    }

    /**
     * Ход легален: правило фигуры, путь свободен (если нужно), и после хода король не под шахом.
     */
    public boolean isLegalMove(Position from, Position to) {
        if (from.equals(to)) return false;
        Piece piece = getPiece(from);
        if (piece == null || piece.getColor() != currentTurn) return false;
        if (!piece.isValidMove(to, this)) return false;
        if (piece.isPathRequired() && !isPathClear(from, to)) return false;
        Piece target = getPiece(to);
        if (target != null && target.getColor() == piece.getColor()) return false;
        return !wouldLeaveKingInCheck(from, to);
    }

    private boolean wouldLeaveKingInCheck(Position from, Position to) {
        Piece piece = getPiece(from);
        Piece target = getPiece(to);
        setPiece(from, null);
        setPiece(to, piece);
        if (piece != null) piece.setPosition(to);
        boolean inCheck = isKingInCheck(piece.getColor());
        setPiece(from, piece);
        setPiece(to, target);
        if (piece != null) piece.setPosition(from);
        if (target != null) target.setPosition(to);
        return inCheck;
    }

    public boolean isKingInCheck(Color color) {
        Position kingPos = findKing(color);
        if (kingPos == null) return false;
        Color opponent = color == Color.WHITE ? Color.BLACK : Color.WHITE;
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                Piece p = getPiece(x, y);
                if (p != null && p.getColor() == opponent) {
                    if (p.isValidMove(kingPos, this)) {
                        if (!p.isPathRequired() || isPathClear(p.getPosition(), kingPos)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    private Position findKing(Color color) {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                Piece p = getPiece(x, y);
                if (p instanceof King && p.getColor() == color) {
                    return new Position(x, y);
                }
            }
        }
        return null;
    }

    public boolean hasLegalMoves(Color color) {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                Position from = new Position(x, y);
                if (!getLegalMoves(from).isEmpty()) return true;
            }
        }
        return false;
    }

    private void updateGameState() {
        Color other = currentTurn; // только что ходивший — теперь другой
        if (isKingInCheck(other)) {
            gameState = hasLegalMoves(other) ? GameState.CHECK : GameState.CHECKMATE;
        } else {
            gameState = hasLegalMoves(other) ? GameState.IN_PROGRESS : GameState.STALEMATE;
        }
    }

    private void initStartingPosition() {
        // === Белые (WHITE) ===
        // Ряд 1 (y = 0)
        setPiece(new Position(0, 0), new Rook(Color.WHITE, new Position(0, 0)));    // a1
        setPiece(new Position(1, 0), new Knight(Color.WHITE, new Position(1, 0)));  // b1
        setPiece(new Position(2, 0), new Bishop(Color.WHITE, new Position(2, 0)));  // c1
        setPiece(new Position(3, 0), new Vizier(Color.WHITE, new Position(3, 0)));  // d1
        setPiece(new Position(4, 0), new Giraffe(Color.WHITE, new Position(4, 0))); // e1
        setPiece(new Position(5, 0), new King(Color.WHITE, new Position(5, 0)));    // f1
        setPiece(new Position(6, 0), new Queen(Color.WHITE, new Position(6, 0)));   // g1 (Генерал)
        setPiece(new Position(7, 0), new Bishop(Color.WHITE, new Position(7, 0)));  // h1
        setPiece(new Position(8, 0), new Knight(Color.WHITE, new Position(8, 0)));  // i1
        setPiece(new Position(9, 0), new Rook(Color.WHITE, new Position(9, 0)));    // j1

        // Ряд 2 (y = 1) - Пешки a2-d2, g2-j2 и Боевые машины e2-f2
        setPiece(new Position(0, 1), new Pawn(Color.WHITE, new Position(0, 1)));    // a2
        setPiece(new Position(1, 1), new Pawn(Color.WHITE, new Position(1, 1)));    // b2
        setPiece(new Position(2, 1), new Pawn(Color.WHITE, new Position(2, 1)));    // c2
        setPiece(new Position(3, 1), new Pawn(Color.WHITE, new Position(3, 1)));    // d2
        setPiece(new Position(4, 1), new CombatMachine(Color.WHITE, new Position(4, 1))); // e2
        setPiece(new Position(5, 1), new CombatMachine(Color.WHITE, new Position(5, 1))); // f2
        setPiece(new Position(6, 1), new Pawn(Color.WHITE, new Position(6, 1)));    // g2
        setPiece(new Position(7, 1), new Pawn(Color.WHITE, new Position(7, 1)));    // h2
        setPiece(new Position(8, 1), new Pawn(Color.WHITE, new Position(8, 1)));    // i2
        setPiece(new Position(9, 1), new Pawn(Color.WHITE, new Position(9, 1)));    // j2

        // Ряд 3 (y = 2) - Выдвинутые пешки e3-f3
        setPiece(new Position(4, 2), new Pawn(Color.WHITE, new Position(4, 2)));    // e3
        setPiece(new Position(5, 2), new Pawn(Color.WHITE, new Position(5, 2)));    // f3

        // === Чёрные (BLACK) ===
        // Ряд 10 (y = 9)
        setPiece(new Position(0, 9), new Rook(Color.BLACK, new Position(0, 9)));    // a10
        setPiece(new Position(1, 9), new Knight(Color.BLACK, new Position(1, 9)));  // b10
        setPiece(new Position(2, 9), new Bishop(Color.BLACK, new Position(2, 9)));  // c10
        setPiece(new Position(3, 9), new Queen(Color.BLACK, new Position(3, 9)));   // d10 (Генерал)
        setPiece(new Position(4, 9), new King(Color.BLACK, new Position(4, 9)));    // e10
        setPiece(new Position(5, 9), new Giraffe(Color.BLACK, new Position(5, 9))); // f10
        setPiece(new Position(6, 9), new Vizier(Color.BLACK, new Position(6, 9)));  // g10
        setPiece(new Position(7, 9), new Bishop(Color.BLACK, new Position(7, 9)));  // h10
        setPiece(new Position(8, 9), new Knight(Color.BLACK, new Position(8, 9)));  // i10
        setPiece(new Position(9, 9), new Rook(Color.BLACK, new Position(9, 9)));    // j10

        // Ряд 9 (y = 8) - Пешки a9-d9, g9-j9 и Боевые машины e9-f9
        setPiece(new Position(0, 8), new Pawn(Color.BLACK, new Position(0, 8)));    // a9
        setPiece(new Position(1, 8), new Pawn(Color.BLACK, new Position(1, 8)));    // b9
        setPiece(new Position(2, 8), new Pawn(Color.BLACK, new Position(2, 8)));    // c9
        setPiece(new Position(3, 8), new Pawn(Color.BLACK, new Position(3, 8)));    // d9
        setPiece(new Position(4, 8), new CombatMachine(Color.BLACK, new Position(4, 8))); // e9
        setPiece(new Position(5, 8), new CombatMachine(Color.BLACK, new Position(5, 8))); // f9
        setPiece(new Position(6, 8), new Pawn(Color.BLACK, new Position(6, 8)));    // g9
        setPiece(new Position(7, 8), new Pawn(Color.BLACK, new Position(7, 8)));    // h9
        setPiece(new Position(8, 8), new Pawn(Color.BLACK, new Position(8, 8)));    // i9
        setPiece(new Position(9, 8), new Pawn(Color.BLACK, new Position(9, 8)));    // j9

        // Ряд 8 (y = 7) - Выдвинутые пешки e8-f8
        setPiece(new Position(4, 7), new Pawn(Color.BLACK, new Position(4, 7)));    // e8
        setPiece(new Position(5, 7), new Pawn(Color.BLACK, new Position(5, 7)));    // f8
    }

    public void reset() {
        for (int x = 0; x < SIZE; x++) {
            for (int y = 0; y < SIZE; y++) {
                grid[x][y] = null;
            }
        }
        currentTurn = Color.WHITE;
        gameState = GameState.IN_PROGRESS;
        lastMoveFrom = null;
        lastMoveTo = null;
        lastMoveNotation = null;
        initStartingPosition();
    }

    public Position getLastMoveFrom() {
        return lastMoveFrom;
    }

    public Position getLastMoveTo() {
        return lastMoveTo;
    }

    public String getLastMoveNotation() {
        return lastMoveNotation;
    }

    public void promotePawn(Position pos, Piece newPiece) {
        Piece p = getPiece(pos);
        if (p instanceof Pawn && newPiece != null && newPiece.getColor() == p.getColor()) {
            setPiece(pos, newPiece);
        }
    }
}
