package assignment2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GamePlayWindow extends JFrame {
    private int boardSize;
    private Game game;
    private JButton[][] buttons;
    private int selectedRow = -1;
    private int selectedCol = -1;

    public GamePlayWindow(int boardSize, Game game) {
        this.boardSize = boardSize;
        this.game = game;
        this.buttons = new JButton[boardSize][boardSize];

        setTitle("Break-through Game");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowClosing(java.awt.event.WindowEvent windowEvent) {
                int option = JOptionPane.showConfirmDialog(
                    GamePlayWindow.this,
                    "Are you sure you want to exit?",
                    "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
                );

                if (option == JOptionPane.YES_OPTION) {
                    System.exit(0);
                }
            }
        });

        initializeBoard();
    }

    private void initializeBoard() {
        JPanel boardPanel = new JPanel(new GridLayout(boardSize, boardSize));
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                JButton button = new JButton();
                button.setPreferredSize(new Dimension(50, 50));
                button.addActionListener(new ButtonClickListener(row, col));
                buttons[row][col] = button;
                boardPanel.add(button);
            }
        }
        add(boardPanel, BorderLayout.CENTER);
    }

    public void display() {
        setVisible(true);
    }

    public void updateBoard() {
        for (int row = 0; row < boardSize; row++) {
            for (int col = 0; col < boardSize; col++) {
                Doll doll = game.getBoard().getDollAt(row, col);
                if (doll != null) {
                    buttons[row][col].setText(doll.getPlayer().isPlayerOne() ? "P1" : "P2");
                } else {
                    buttons[row][col].setText("");
                }
            }
        }
    }

    public void showWinner(String playerName) {
        JOptionPane.showMessageDialog(this, playerName + " wins!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
    }

    public void updateTurnIndicator(String playerName) {
        setTitle("Break-through Game - " + playerName + "'s Turn");
    }

    private class ButtonClickListener implements ActionListener {
        private int row, col;

        public ButtonClickListener(int row, int col) {
            this.row = row;
            this.col = col;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            if (selectedRow == -1 && selectedCol == -1) {
                selectedRow = row;
                selectedCol = col;
            } else {
                int targetRow = row;
                int targetCol = col;
                game.handleMove(selectedRow, selectedCol, targetRow, targetCol);

                selectedRow = -1;
                selectedCol = -1;
                updateBoard();
            }
        }
    }
}
