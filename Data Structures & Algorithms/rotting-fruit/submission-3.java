class Solution {

    private static final int[][] directions = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public int orangesRotting(int[][] grid) {

        Queue<int[]> rottenCells = new ArrayDeque<>();
        int freshFruits = 0;

        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {

                if (grid[i][j] == 2) {
                    rottenCells.offer(new int[]{i, j});
                } else if (grid[i][j] == 1) {
                    freshFruits++;
                }
            }
        }

        int minutes = 0;

        while (!rottenCells.isEmpty() && freshFruits > 0) {

            int levelSize = rottenCells.size();

            for (int i = 0; i < levelSize; i++) {

                int[] cell = rottenCells.poll();
                int r = cell[0], c = cell[1];

                for (int[] dir : directions) {

                    int row = r + dir[0];
                    int col = c + dir[1];

                    if (isFresh(row, col, grid)) {

                        grid[row][col] = 2;
                        freshFruits--;

                        rottenCells.offer(new int[]{row, col});
                    }
                }
            }

            minutes++;
        }

        return freshFruits > 0 ? -1 : minutes;
    }

    private boolean isFresh(int r, int c, int[][] grid) {

        if (r < 0 || r >= grid.length ||
            c < 0 || c >= grid[0].length) {
            return false;
        }

        return grid[r][c] == 1;
    }
}