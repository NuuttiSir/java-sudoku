import javax.swing.JFrame;

class Main {
    static boolean isSafe(int[][] board, int row, int col, int num) {
        for (int i = 0; i < 9; i++) {
            if (board[row][i] == num)
                return false;
        }
        for (int i = 0; i < 9; i++) {
            if (board[i][col] == num)
                return false;
        }

        int startRow = row - (row % 3);
        int startCol = col - (col % 3);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i + startRow][j + startCol] == num)
                    return false;
            }
        }
        return true;
    }

    static boolean solveSudokuBoard(int[][] board, int row, int col) {
        if (row == 9)
            return true;

        if (col == 9)
            return solveSudokuBoard(board, row + 1, 0);

        if (board[row][col] != 0)
            return solveSudokuBoard(board, row, col + 1);

        for (int num = 1; num <= 9; num++) {
            if (isSafe(board, row, col, num)) {
                board[row][col] = num;
                if (solveSudokuBoard(board, row, col + 1))
                    return true;
                board[row][col] = 0;
            }
        }

        return false;
    }

    static void solveSudoku(int[][] board) {
        solveSudokuBoard(board, 0, 0);
    }

    public static void main(String[] args) {
        int[][] board = {
                { 7, 0, 0, 0, 0, 2, 0, 9, 4 },
                { 0, 0, 0, 0, 0, 0, 6, 0, 0 },
                { 5, 0, 0, 0, 8, 9, 0, 2, 0 },
                { 4, 0, 0, 0, 0, 0, 0, 8, 7 },
                { 2, 8, 0, 4, 7, 0, 5, 0, 0 },
                { 0, 5, 0, 0, 0, 0, 0, 1, 0 },
                { 0, 0, 0, 9, 5, 0, 0, 0, 8 },
                { 0, 0, 0, 0, 0, 8, 9, 0, 1 },
                { 0, 0, 0, 0, 0, 1, 0, 0, 0 }
        };
        JFrame frame = new JFrame();
        frame.setSize(200, 200);
        frame.setLayout(null);
        frame.setVisible(true);

        if (solveSudokuBoard(board, 0, 0)) {
            for (int i = 0; i < board.length; i++) {
                for (int j = 0; j < board[i].length; j++)
                    System.out.print(board[i][j] + " ");
                System.out.println();
            }
        } else {
            System.out.println("No solution exists");
        }
    }
}
