/*
Once again, multi BFS from each rotten orange (grid val == 2)

we do BFS
count no of levels it needed for the queue to become empty
return the levels as cycles or mins needed

*/
class Solution {

    private static final int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public int orangesRotting(int[][] grid) {

        Queue<int[]> rottenCells = new ArrayDeque<>();
        int freshFruits = 0;

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){

                if(grid[i][j] == 2){
                    rottenCells.offer(new int[]{i, j});
                } else if (grid[i][j] == 1){
                    freshFruits++;
                }

            }
        }

        if(freshFruits == 0){
            return 0; // no fresh fruits at all in the grid.
        }

        int currLevelLen = rottenCells.size();
        int levels = 0;

        while(!rottenCells.isEmpty()){

            int[] cell = rottenCells.poll();
            currLevelLen--;

            int r = cell[0], c = cell[1];

            for(int[] dir : directions){
                int row = r + dir[0], col = c + dir[1];

                if(isFresh(row, col, grid)){
                    grid[row][col] = 2;
                    freshFruits--;
                    rottenCells.offer(new int[]{row, col});
                }     
            }

            if(currLevelLen == 0 && rottenCells.size() > 0){
                currLevelLen = rottenCells.size();
                levels++;
            }

        }

        if(freshFruits > 0 || levels <= 0){
            return -1; //all fresh fruit cannot be reached by rot. or No rotten fruits at all
        }

        return levels;
    }

    private boolean isFresh(int r, int c, int[][] grid){
        if( r < 0 || r >= grid.length || c < 0 || c >= grid[0].length){
            return false;
        }

        if(grid[r][c] == 1){
            return true;
        }

        return false;
    }
}
