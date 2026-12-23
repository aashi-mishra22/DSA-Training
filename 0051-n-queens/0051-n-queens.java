class Solution {
        List<List<String>> result = new ArrayList<>();

    Set<Integer> cols = new HashSet<>();
    Set<Integer> diag1 = new HashSet<>();
    Set<Integer> diag2 = new HashSet<>();

    public List<List<String>> solveNQueens(int n) {

        char[][] board = new char[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        backtrack(0, n, board);

        return result;
    }

    void backtrack(int row, int n, char[][] board) {

        // All queens are placed
        if (row == n) {

            List<String> solution = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                solution.add(new String(board[i]));
            }

            result.add(solution);
            return;
        }

        // Try every column
        for (int col = 0; col < n; col++) {

            int d1 = row - col;
            int d2 = row + col;

            // Check whether position is safe
            if (cols.contains(col) ||
                diag1.contains(d1) ||
                diag2.contains(d2)) {
                continue;
            }

            // Place queen
            board[row][col] = 'Q';

            cols.add(col);
            diag1.add(d1);
            diag2.add(d2);

            // Move to next row
            backtrack(row + 1, n, board);

            // Backtracking: remove queen
            board[row][col] = '.';

            cols.remove(col);
            diag1.remove(d1);
            diag2.remove(d2);
        }

    }
}