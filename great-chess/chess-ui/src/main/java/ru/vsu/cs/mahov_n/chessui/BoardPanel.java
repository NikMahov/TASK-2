package ru.vsu.cs.mahov_n.chessui;

import ru.vsu.cs.mahov_n.chessengine.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import java.util.function.Consumer;

/**
 * Панель доски 10×10. Клик по фигуре — подсветка ходов; клик по подсвеченной клетке — ход.
 */
public class BoardPanel extends JPanel {

    private static final int CELL_SIZE = 52;
    private static final java.awt.Color LIGHT = new java.awt.Color(0xF0D9B5);
    private static final java.awt.Color DARK = new java.awt.Color(0xB58863);
    private static final java.awt.Color HIGHLIGHT = new java.awt.Color(0x7FC97F);
    private static final java.awt.Color SELECTED = new java.awt.Color(0xBBCC44);
    private static final java.awt.Color LAST_MOVE = new java.awt.Color(0xCDD26A);

    private final Board board;
    private final Consumer<String> onStatusUpdate;
    private final Consumer<String> onMoveMade;
    private Position selected = null;
    private List<Position> legalMoves = List.of();

    public BoardPanel(Board board, Consumer<String> onStatusUpdate, Consumer<String> onMoveMade) {
        this.board = board;
        this.onStatusUpdate = onStatusUpdate;
        this.onMoveMade = onMoveMade != null ? onMoveMade : s -> {};
        setLayout(new GridLayout(Board.SIZE, Board.SIZE, 0, 0));
        setPreferredSize(new Dimension(Board.SIZE * CELL_SIZE, Board.SIZE * CELL_SIZE));
        setMinimumSize(new Dimension(Board.SIZE * CELL_SIZE, Board.SIZE * CELL_SIZE));
        setBackground(DARK);
        setOpaque(true);

        for (int y = Board.SIZE - 1; y >= 0; y--) {
            for (int x = 0; x < Board.SIZE; x++) {
                JPanel cell = new JPanel(new GridBagLayout());
                cell.setPreferredSize(new Dimension(CELL_SIZE, CELL_SIZE));
                cell.setOpaque(true);
                final int fx = x;
                final int fy = y;
                cell.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        handleClick(new Position(fx, fy));
                    }
                });
                add(cell);
            }
        }
        refreshAllCells();
    }

    private void handleClick(Position pos) {
        GameState state = board.getGameState();
        if (state == GameState.CHECKMATE || state == GameState.STALEMATE) {
            return;
        }

        if (selected != null && legalMoves.contains(pos)) {
            boolean moved = board.tryMove(selected, pos);
            if (moved) {
                String notation = board.getLastMoveNotation();
                if (notation != null) onMoveMade.accept(notation);
                selected = null;
                legalMoves = List.of();
                refreshAllCells();
                updateStatus();
                if (board.getGameState() == GameState.CHECKMATE || board.getGameState() == GameState.STALEMATE) {
                    ((ChessFrame) SwingUtilities.getWindowAncestor(this)).showGameOver(board.getGameState());
                }
                return;
            }
        }

        Piece p = board.getPiece(pos);
        if (p != null && p.getColor() == board.getCurrentTurn()) {
            selected = pos;
            legalMoves = board.getLegalMoves(pos);
        } else {
            selected = null;
            legalMoves = List.of();
        }
        refreshAllCells();
        updateStatus();
    }

    private void updateStatus() {
        if (onStatusUpdate == null) return;
        GameState state = board.getGameState();
        String turn = board.getCurrentTurn() == ru.vsu.cs.mahov_n.chessengine.Color.WHITE ? "Белые" : "Чёрные";
        String status = turn + " ходят";
        if (state == GameState.CHECK) status = "Шах! " + status;
        onStatusUpdate.accept(status);
    }

    void clearSelection() {
        selected = null;
        legalMoves = List.of();
    }

    void refreshAllCells() {
        Component[] comps = getComponents();
        int idx = 0;
        for (int y = Board.SIZE - 1; y >= 0; y--) {
            for (int x = 0; x < Board.SIZE; x++) {
                JPanel cell = (JPanel) comps[idx++];
                Position pos = new Position(x, y);
                boolean light = (x + y) % 2 != 0; // a1 (0,0) — тёмное поле
                java.awt.Color bg = light ? LIGHT : DARK;
                if (pos.equals(selected)) bg = SELECTED;
                else if (legalMoves.contains(pos)) bg = HIGHLIGHT;
                else if (pos.equals(board.getLastMoveFrom()) || pos.equals(board.getLastMoveTo())) bg = LAST_MOVE;
                cell.setBackground(bg);
                cell.removeAll();
                Piece piece = board.getPiece(pos);
                if (piece != null) {
                    JLabel label = createPieceLabel(piece, bg);
                    cell.add(label);
                }
            }
        }
        this.revalidate();
        this.repaint();
    }

    private JLabel createPieceLabel(Piece piece, java.awt.Color cellBg) {
        String symbol = piece.getSymbol();
        boolean white = piece.getColor() == ru.vsu.cs.mahov_n.chessengine.Color.WHITE;
        JLabel label = new JLabel();
        label.setFont(new Font(Font.SERIF, Font.BOLD, 28));
        boolean lightCell = cellBg.equals(LIGHT) || cellBg.equals(HIGHLIGHT) || cellBg.equals(SELECTED) || cellBg.equals(LAST_MOVE);
        if (white && lightCell && symbol.length() == 1 && Character.isLetter(symbol.charAt(0))) {
            label.setText("<html><span style='color:white;text-shadow:0 0 2px #333,1px 1px 0 #333,-1px -1px 0 #333'>" + symbol + "</span></html>");
        } else {
            label.setText(symbol);
            label.setForeground(white ? java.awt.Color.WHITE : java.awt.Color.BLACK);
        }
        return label;
    }
}
