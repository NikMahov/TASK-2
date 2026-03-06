package ru.vsu.cs.mahov_n.chessengine;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Этап 4: Игровые состояния — шах, запрет самоубийства, мат, пат, превращение пешки.
 */
class GameStateTest {

    private Board board;

    @BeforeEach
    void setUp() {
        board = new Board();
        BoardTestUtils.clearBoard(board);
    }

    // --- Проверка шаха (isKingInCheck) ---

    @Test
    void isKingInCheck_rookOnSameFile_noPieceBetween_returnsTrue() {
        Position kingPos = Position.fromNotation("e5");
        Position rookPos = Position.fromNotation("e8");
        board.setPiece(kingPos, new King(Color.WHITE, kingPos));
        board.setPiece(rookPos, new Rook(Color.BLACK, rookPos));
        board.setCurrentTurn(Color.WHITE);
        assertTrue(board.isKingInCheck(Color.WHITE));
    }

    @Test
    void isKingInCheck_pawnBetween_returnsFalse() {
        Position kingPos = Position.fromNotation("e5");
        Position rookPos = Position.fromNotation("e8");
        Position pawnPos = Position.fromNotation("e6");
        board.setPiece(kingPos, new King(Color.WHITE, kingPos));
        board.setPiece(rookPos, new Rook(Color.BLACK, rookPos));
        board.setPiece(pawnPos, new Pawn(Color.WHITE, pawnPos));
        board.setCurrentTurn(Color.WHITE);
        assertFalse(board.isKingInCheck(Color.WHITE));
    }

    // --- Запрет самоубийства (wouldLeaveKingInCheck через tryMove / isLegalMove) ---

    @Test
    void tryMove_pinnedPiece_returnsFalse() {
        // Король на e1, ладья на e2 прикрывает его от черной ладьи на e8
        Position kingPos = Position.fromNotation("e1");
        Position whiteRookPos = Position.fromNotation("e2");
        Position blackRookPos = Position.fromNotation("e8");
        board.setPiece(kingPos, new King(Color.WHITE, kingPos));
        board.setPiece(whiteRookPos, new Rook(Color.WHITE, whiteRookPos));
        board.setPiece(blackRookPos, new Rook(Color.BLACK, blackRookPos));
        board.setCurrentTurn(Color.WHITE);
        // Ход ладьёй в сторону — оставляет короля под шахом
        assertFalse(board.tryMove(whiteRookPos, Position.fromNotation("a2")));
    }

    @Test
    void tryMove_kingToAttackedSquare_returnsFalse() {
        Position kingPos = Position.fromNotation("e5");
        Position rookPos = Position.fromNotation("e8");
        board.setPiece(kingPos, new King(Color.WHITE, kingPos));
        board.setPiece(rookPos, new Rook(Color.BLACK, rookPos));
        board.setCurrentTurn(Color.WHITE);
        assertFalse(board.tryMove(kingPos, Position.fromNotation("e6")));
    }

    // --- Мат ---

    @Test
    void gameState_afterCheckmatingMove_isCheckmate() {
        // Чёрный король a10; белые: ладья a9 (шах), ферзь b9, слон b8 (прикрывает a9 — король не может забрать ладью)
        Position blackKing = Position.fromNotation("a10");
        Position whiteRook = Position.fromNotation("a8");
        Position whiteQueen = Position.fromNotation("b9");
        Position whiteBishop = Position.fromNotation("b8");
        board.setPiece(blackKing, new King(Color.BLACK, blackKing));
        board.setPiece(whiteRook, new Rook(Color.WHITE, whiteRook));
        board.setPiece(whiteQueen, new Queen(Color.WHITE, whiteQueen));
        board.setPiece(whiteBishop, new Bishop(Color.WHITE, whiteBishop));
        board.setCurrentTurn(Color.WHITE);
        board.movePiece(whiteRook, Position.fromNotation("a9"));
        assertEquals(GameState.CHECKMATE, board.getGameState());
    }

    // --- Пат ---

    @Test
    void gameState_stalemate_isStalemate() {
        // Чёрный король a10, белые король c9 и ферзь b8 — ход чёрных, не под шахом, ходов нет
        Position blackKing = Position.fromNotation("a10");
        Position whiteKing = Position.fromNotation("c9");
        Position whiteQueenFrom = Position.fromNotation("a8");
        Position whiteQueenTo = Position.fromNotation("b8");
        board.setPiece(blackKing, new King(Color.BLACK, blackKing));
        board.setPiece(whiteKing, new King(Color.WHITE, whiteKing));
        board.setPiece(whiteQueenFrom, new Queen(Color.WHITE, whiteQueenFrom));
        board.setCurrentTurn(Color.WHITE);
        board.movePiece(whiteQueenFrom, whiteQueenTo);
        assertEquals(GameState.STALEMATE, board.getGameState());
    }

    // --- Превращение пешки ---

    @Test
    void pawnPromotion_onLastRank_becomesQueen() {
        Position a9 = Position.fromNotation("a9");
        Position a10 = Position.fromNotation("a10");
        Pawn pawn = new Pawn(Color.WHITE, a9);
        board.setPiece(a9, pawn);
        board.setCurrentTurn(Color.WHITE);
        board.movePiece(a9, a10);
        Piece onLast = board.getPiece(a10);
        assertNotNull(onLast);
        assertTrue(onLast instanceof Queen);
        assertEquals(Color.WHITE, onLast.getColor());
    }
}
