/*
we cans start with a water cell 0
-1s are not traversable
INF are traversale.

from 0 BFS along all INFs.
replaced immediate ones with distance value = 1
replace the next level of BFS with distance value 1 + 1 and so on.

Imp there can be multiple treasure closer to a land cell
so first 0 BFS could give us a distance of 5
the second 0 BFS could give us a distance of just 2

meaning we cannot consider visted as != INF
we should perhaps consider any cell that has value > distance as not visited
and < as visited

conviniently this could help skip the water cells tha are always at -1

so Do BFS if the cell value is > distance
else return

no need to retrun any values

*/

/*
We are doing a DFS, not BFS. re implement.

Multi value BFS ?
we could collect all the 0s into a queue
then BFS from each of them?

yes

*/

class Solution {

    private static final int[][] directions = {{-1,0}, {1,0}, {0,-1}, {0,1}};

    public void islandsAndTreasure(int[][] grid) {

        Queue<int[]> cells = new ArrayDeque<>();
        //visited?

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j< grid[0].length; j++){

                if(grid[i][j] == 0){
                    cells.offer(new int[]{i, j});
                }
            }
        }


        //we have all the 0s now in cells. BFS for each level
        int currLevelLen = cells.size(); //say 3
        // int currDist = 0; //grid[r][c] already gives the same value

        while(!cells.isEmpty()){

            int[] cell = cells.poll();
            int r = cell[0], c = cell[1];
            currLevelLen--;

            for(int[] dir : directions){

                int row = r + dir[0], col = c + dir[1];

                if(toBeProcessed(row, col, grid)){
                    grid[row][col] = grid[r][c] + 1;
                    cells.offer(new int[]{row, col});
                }
                
            }

            if(currLevelLen == 0){
                currLevelLen = cells.size();
            }

        }
        
    }

    private boolean toBeProcessed(int r, int c, int[][] grid){

        if( r < 0 || r >= grid.length || c < 0 || c >= grid[0].length){
            return false;
        }

        if(grid[r][c] != Integer.MAX_VALUE){
            return false;
        }

        return true;
    }
}
