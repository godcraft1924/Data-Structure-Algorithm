class Solution {
    boolean isValid(char[][] board, int row, int col, char d) {
        for (int i = 0; i < 9; i++) {
            if (i != row && board[i][col] == d) return false;
            if (i != col && board[row][i] == d) return false;
        }

        int start_i = (row / 3) * 3;
        int start_j = (col / 3) * 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                int r = start_i + i;
                int c = start_j + j;
                if ((r != row || c != col) && board[r][c] == d) {
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isValidSudoku(char[][] board) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (board[i][j] != '.') {
                    if (!isValid(board, i, j, board[i][j])) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
