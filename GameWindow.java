package assignment2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameWindow extends JFrame {
    private int boardSize;
    private Game game;

    public GameWindow() {
        setTitle("Choose Board Size");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JLabel label = new JLabel("Choose a board size:", JLabel.CENTER);
        add(label, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(1, 3)); 
        add(panel, BorderLayout.CENTER);

        JButton button6x6 = new JButton("6x6");
        JButton button8x8 = new JButton("8x8");
        JButton button10x10 = new JButton("10x10");

        button6x6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startGame(6);
            }
        });

        button8x8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startGame(8);
            }
        });

        button10x10.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startGame(10);
            }
        });

        panel.add(button6x6);
        panel.add(button8x8);
        panel.add(button10x10);
    }

    private void startGame(int selectedSize) {
        game = new Game(selectedSize);

        this.setVisible(false);

        game.startGame();
    }

    public static void main(String[] args) {
        GameWindow gameWindow = new GameWindow();
        gameWindow.setVisible(true);
    }
}
