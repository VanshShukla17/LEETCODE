class Solution {
    public List<List<String>> solveNQueens(int n) {
        List<List<String>> ans = new ArrayList<>();
        int[] leftRow = new int[n];
        int[] lowerDiag = new int[(2 * n) - 1];
        int[] upperDiag = new int[(2 * n) - 1];
        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        solve(0, board, ans, n, leftRow, lowerDiag, upperDiag);

        return ans;
    }

    public static void solve(int col, char[][] board, List<List<String>> ans, int n, int[] leftRow, int[] lowerDiag,
            int[] upperDiag) {
        if (col == n) {
            List<String> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }
        for (int row = 0; row < n; row++) {
            if (leftRow[row] == 0 && lowerDiag[row + col] == 0
                    && upperDiag[(n - 1) + col - row] == 0) {

                leftRow[row] = 1;
                lowerDiag[row + col] = 1;
                upperDiag[(n - 1) + col - row] = 1;
                board[row][col] = 'Q';
                solve(col + 1, board, ans, n, leftRow, lowerDiag, upperDiag);
                board[row][col] = '.';
                leftRow[row] = 0;
                lowerDiag[row + col] = 0;
                upperDiag[(n - 1) + col - row] = 0;
            }
        }
    }

}