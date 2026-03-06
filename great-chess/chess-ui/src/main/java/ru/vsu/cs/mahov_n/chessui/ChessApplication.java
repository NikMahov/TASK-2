package ru.vsu.cs.mahov_n.chessui;

import javax.swing.*;

/**
 * Точка входа приложения Great Chess.
 */
public class ChessApplication {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChessFrame frame = new ChessFrame();
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
