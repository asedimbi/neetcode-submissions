class Solution {

    public List<List<String>> solveNQueens(int n) {

        List<List<String>> result = new ArrayList<>();
        List<String> board = new ArrayList<>();

        Set<Integer> columns = new HashSet<>();
        Set<Integer> diagonals = new HashSet<>();
        Set<Integer> antiDiagonals = new HashSet<>();

        for (int i = 0; i < n; i++) {
            board.add(".".repeat(n));
        }

        backtrack(0, n, board, columns,
                  diagonals, antiDiagonals, result);

        return result;
    }

    private void backtrack(
            int row, int n,
            List<String> board,
            Set<Integer> columns,
            Set<Integer> diagonals,
            Set<Integer> antiDiagonals,
            List<List<String>> result) {

        // Success
        if (row == n) {
            result.add(new ArrayList<>(board));
            return;
        }

        for (int col = 0; col < n; col++) {

            // Pruning
            if (columns.contains(col)
                || diagonals.contains(row - col)
                || antiDiagonals.contains(row + col)) {
                continue;
            }

            // Choose
            StringBuilder sb =
                new StringBuilder(".".repeat(n));

            sb.setCharAt(col, 'Q');
            board.set(row, sb.toString());

            columns.add(col);
            diagonals.add(row - col);
            antiDiagonals.add(row + col);

            // Explore
            backtrack(row + 1, n, board, columns,
                      diagonals, antiDiagonals, result);

            // Undo
            board.set(row, ".".repeat(n));

            columns.remove(col);
            diagonals.remove(row - col);
            antiDiagonals.remove(row + col);
        }
    }
}