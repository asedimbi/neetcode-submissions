//same as connected components, or no of islands. just need to accumulate component size

class Solution {

    private static final int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int maxAreaOfIsland(int[][] grid) {
        
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        int maxArea = 0;

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){

                if(!visited[i][j] && grid[i][j] == 1){
                    maxArea = Math.max(maxArea, dfs(i, j, grid, visited));
                }
            }
        }

        return maxArea;
    }

    private int dfs(int r, int c, int[][] grid, boolean[][] visited){

        //check bounds
        if( r < 0 || r >= grid.length ||
            c < 0 || c >= grid[0].length){
                return 0;
        }

        //visited already or not a land cell
        if(visited[r][c] || grid[r][c] == 0){
            return 0;
        }

        visited[r][c] = true;
        int area = 1;

        for(int[] dir : directions){
            area += dfs(r + dir[0], c + dir[1], grid, visited);
        }

        return area;

    }
}
