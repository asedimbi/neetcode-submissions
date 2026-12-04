class Solution {

    private static final int[][] directions = {
        {-1, 0}, {1, 0}, {0, -1}, {0, 1}
    };

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int m = heights.length, n = heights[0].length;

        List<List<Integer>> result = new ArrayList<>();

        int[][] pacific = new int[m][n];
        int[][] atlantic = new int[m][n];

        Queue<int[]> pacificQueue = new ArrayDeque<>();
        Queue<int[]> atlanticQueue = new ArrayDeque<>();

        // Left and right boundaries
        for (int i = 0; i < m; i++) {

            pacificQueue.offer(new int[]{i, 0});
            pacific[i][0] = 1;

            atlanticQueue.offer(new int[]{i, n - 1});
            atlantic[i][n - 1] = 1;
        }

        // Top and bottom boundaries
        for (int j = 0; j < n; j++) {

            if (pacific[0][j] == 0) {
                pacificQueue.offer(new int[]{0, j});
                pacific[0][j] = 1;
            }

            if (atlantic[m - 1][j] == 0) {
                atlanticQueue.offer(new int[]{m - 1, j});
                atlantic[m - 1][j] = 1;
            }
        }

        // Independent multi-source BFS traversals
        bfs(pacificQueue, heights, pacific);
        bfs(atlanticQueue, heights, atlantic);

        // Intersection
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (pacific[i][j] + atlantic[i][j] == 2) {
                    result.add(List.of(i, j));
                }
            }
        }

        return result;
    }

    private void bfs(Queue<int[]> queue,
                     int[][] heights, int[][] ocean) {

        while (!queue.isEmpty()) {

            int[] cell = queue.poll();
            int r = cell[0], c = cell[1];

            for (int[] dir : directions) {

                int row = r + dir[0];
                int col = c + dir[1];

                if (outOfBounds(row, col, heights)) {
                    continue;
                }

                if (ocean[row][col] == 1) {
                    continue;
                }

                if (heights[row][col] < heights[r][c]) {
                    continue;
                }

                ocean[row][col] = 1;
                queue.offer(new int[]{row, col});
            }
        }
    }

    private boolean outOfBounds(int r, int c,
                                int[][] heights) {

        return r < 0 || r >= heights.length ||
               c < 0 || c >= heights[0].length;
    }
}