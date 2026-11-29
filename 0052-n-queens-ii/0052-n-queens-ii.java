
class Solution {
    public int totalNQueens(int n) {
        char[][] board = new char[n][n];
        int[] leftRow = new int[n];
        int[] lowerDiag = new int[(2 * n) - 1];
        int[] upperDiag = new int[(2 * n) - 1];
        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        return solve(0, 0,board, n, leftRow, lowerDiag, upperDiag);
    }

    public static int solve(int col,int count, char[][] board, int n, int[] leftRow, int[] lowerDiag,
            int[] upperDiag) {
        if (col == n) {
            return count+1;
        }
        for (int row = 0; row < n; row++) {
            if (leftRow[row] == 0 && lowerDiag[row + col] == 0
                    && upperDiag[(n - 1) + col - row] == 0) {

                leftRow[row] = 1;
                lowerDiag[row + col] = 1;
                upperDiag[(n - 1) + col - row] = 1;
                board[row][col] = 'Q';
                count = solve(col + 1,count, board, n, leftRow, lowerDiag, upperDiag);
                board[row][col] = '.';
                leftRow[row] = 0;
                lowerDiag[row + col] = 0;
                upperDiag[(n - 1) + col - row] = 0;
            }
        }
    return count;
    }
}
