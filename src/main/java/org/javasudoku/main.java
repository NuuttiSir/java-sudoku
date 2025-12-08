package org.javasudoku;

import javax.swing.*;
import java.awt.*;

class Main {
    static int[][] copyBoard(int[][] board) {
        int[][] copy = new int[board.length][board[0].length];
        for (int i = 0; i < board.length; i++)
            System.arraycopy(board[i], 0, copy[i], 0, board[i].length);
        return copy;
    }

    static void main(String[] args) {
        int[][] board = {
                {7, 0, 0, 0, 0, 2, 0, 9, 4},
                {0, 0, 0, 0, 0, 0, 6, 0, 0},
                {5, 0, 0, 0, 8, 9, 0, 2, 0},
                {4, 0, 0, 0, 0, 0, 0, 8, 7},
                {2, 8, 0, 4, 7, 0, 5, 0, 0},
                {0, 5, 0, 0, 0, 0, 0, 1, 0},
                {0, 0, 0, 9, 5, 0, 0, 0, 8},
                {0, 0, 0, 0, 0, 8, 9, 0, 1},
                {0, 0, 0, 0, 0, 1, 0, 0, 0}
        };
        JComponent[][] uiBoard = new JComponent[board.length][board[0].length];
        JFrame frame = new JFrame();

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == 0) {
                    JTextField input = new JTextField();
                    input.setHorizontalAlignment(JTextField.CENTER);
                    input.setBounds(j * 50, i * 50, 50, 50);
                    frame.add(input);
                    uiBoard[i][j] = input;
                } else {
                    JLabel lb = new JLabel(String.valueOf(board[i][j]));
                    lb.setHorizontalAlignment(JLabel.CENTER);
                    lb.setBounds(j * 50, i * 50, 50, 50);
                    frame.add(lb);
                    uiBoard[i][j] = lb;
                }
            }
        }

        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(450,450,25,25);
        submitButton.addActionListener(e -> {

            // Read user input into userBoard
            int[][] userBoard = new int[board.length][board[0].length];
            for (int i = 0; i < uiBoard.length; i++) {
                for (int j = 0; j < uiBoard[i].length; j++) {

                    JComponent c = uiBoard[i][j];
                    if (c instanceof JTextField) {
                        String text = ((JTextField)c).getText();
                        userBoard[i][j] = text.isEmpty() ? 0 : Integer.parseInt(text);
                    } else if (c instanceof JLabel) {
                        userBoard[i][j] = Integer.parseInt(((JLabel)c).getText());
                    }
                }
            }

            // Create copy of original and solve it
            int[][] solvedBoard = copyBoard(board);
            Board.solveSudoku(solvedBoard);

            // Compare
            boolean same = true;
            for (int i = 0; i < solvedBoard.length; i++) {
                for (int j = 0; j < solvedBoard[i].length; j++) {
                    if (uiBoard[i][j] instanceof JTextField && userBoard[i][j] != solvedBoard[i][j]) {
                        //uiBoard[i][j].setBackground(Color.RED);
                        same = false;
                    } else {
                        //uiBoard[i][j].setBackground(Color.WHITE);
                    }
                }
            }

            System.out.println("Solution correct? " + same);
        });

        frame.add(submitButton);
        frame.setSize(board.length * 60, board.length * 60);
        frame.setLayout(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}