package ru.vsu.cs.mahov_n.chessui;

import ru.vsu.cs.mahov_n.chessengine.Board;
import ru.vsu.cs.mahov_n.chessengine.GameState;

import javax.swing.*;
import java.awt.*;
/**
 * Главное окно: доска 10x10 и панель статуса.
 */
public class ChessFrame extends JFrame {

    private final Board board = new Board();
    private final BoardPanel boardPanel;
    private final JLabel statusLabel;
    private final JTextArea historyArea;

    public ChessFrame() {
        setTitle("Great Chess 10×10");
        setLayout(new BorderLayout(0, 8));
        setResizable(false);
        getContentPane().setBackground(new Color(0xB58863));

        statusLabel = new JLabel("Белые ходят");
        statusLabel.setFont(statusLabel.getFont().deriveFont(14f));
        add(statusLabel, BorderLayout.SOUTH);

        historyArea = new JTextArea(20, 12);
        historyArea.setEditable(false);
        historyArea.setFont(historyArea.getFont().deriveFont(12f));
        JScrollPane historyScrollPane = new JScrollPane(historyArea);

        boardPanel = new BoardPanel(board, msg -> statusLabel.setText(msg), moveStr -> historyArea.append(moveStr + "\n"));

        JMenuBar menuBar = new JMenuBar();
        JMenu gameMenu = new JMenu("Игра");
        JMenuItem newGameItem = new JMenuItem("Новая игра");
        newGameItem.addActionListener(e -> {
            board.reset();
            boardPanel.clearSelection();
            boardPanel.refreshAllCells();
            statusLabel.setText("Белые ходят");
            historyArea.setText("");
        });
        gameMenu.add(newGameItem);
        menuBar.add(gameMenu);
        setJMenuBar(menuBar);

        JPanel lettersPanel = new JPanel(new GridLayout(1, 10));
        for (char c = 'a'; c <= 'j'; c++) {
            JLabel l = new JLabel(String.valueOf(c), SwingConstants.CENTER);
            l.setFont(l.getFont().deriveFont(12f));
            lettersPanel.add(l);
        }
        JPanel numbersPanel = new JPanel(new GridLayout(10, 1));
        for (int i = 10; i >= 1; i--) {
            JLabel l = new JLabel(" " + i, SwingConstants.RIGHT);
            l.setFont(l.getFont().deriveFont(12f));
            numbersPanel.add(l);
        }
        JPanel corner = new JPanel();
        corner.setPreferredSize(new Dimension(24, 24));

        JPanel leftColumn = new JPanel(new BorderLayout());
        leftColumn.add(numbersPanel, BorderLayout.CENTER);
        leftColumn.add(corner, BorderLayout.SOUTH);

        JPanel centerPart = new JPanel(new BorderLayout());
        centerPart.add(boardPanel, BorderLayout.CENTER);
        centerPart.add(lettersPanel, BorderLayout.SOUTH);

        JPanel boardWrapper = new JPanel(new BorderLayout());
        boardWrapper.setOpaque(true);
        boardWrapper.setBackground(new Color(0xB58863));
        boardWrapper.add(leftColumn, BorderLayout.WEST);
        boardWrapper.add(centerPart, BorderLayout.CENTER);

        add(boardWrapper, BorderLayout.CENTER);
        add(historyScrollPane, BorderLayout.EAST);

        pack();
        setLocationRelativeTo(null);
    }

    public void showGameOver(GameState state) {
        String msg = switch (state) {
            case CHECKMATE -> board.getCurrentTurn() == ru.vsu.cs.mahov_n.chessengine.Color.WHITE
                ? "Мат. Победа чёрных." : "Мат. Победа белых.";
            case STALEMATE -> "Пат. Ничья.";
            default -> "";
        };
        if (!msg.isEmpty()) {
            JOptionPane.showMessageDialog(this, msg, "Игра окончена", JOptionPane.INFORMATION_MESSAGE);
        }
    }
}
