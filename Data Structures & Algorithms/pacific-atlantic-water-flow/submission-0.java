/*

Think of rotting oranges. we spread the rot.
we should spread the connection with ocean

pacific matrx
atlantic matrix

for pacific start at 00
we mark 1 as row == 0 or col == 0
we do dfs spread to any cells up or down or right or left and having height greater than current
we send prev height to a dfs call.
if neigther row ==0 or col == 0, if with in bounds, and if height is greater than prev height we can mark as 1
then we send this height to next dfs call.

when we hit a cell out of bounds, or having lesser height we return back without marking.
we keep track of all visited cells? - this is the most confusing for me

unreachable cells are at most tried 4 different times, from each of the 4 directions.
still within the time complexity bounds


*/

class Solution {

    private static final int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        
        int m = heights.length, n = heights[0].length;
        List<List<Integer>> result = new ArrayList();


        int[][] pacific = new int[m][n];
        int[][] atlantic = new int[m][n];

        //mark all cells connected to pacific, from left column edge
        for(int i = 0, j = 0; i < m; i++){
            dfs(i, j, heights[i][j], heights, pacific);
        }

        //mark all cells connected to pacific, from top row edge
        for(int i = 0, j = 0; j < n; j++){
            dfs(i, j, heights[i][j], heights, pacific);
        }


        //mark all cells connected to atlantic, from right column edge
        for(int i = 0, j = n - 1; i < m; i++){
            dfs(i, j, heights[i][j], heights, atlantic);
        }

        //mark all cells connected to atlantic, from bottom row edge
        for(int i = m - 1, j = 0; j < n; j++){
            dfs(i, j, heights[i][j], heights, atlantic);
        }

        // System.out.println("Islands :");
        // for(int i = 0; i < m ; i++){
        //     System.out.println(Arrays.toString(heights[i]));
        // }

        // System.out.println("Pacific: ");
        // for(int i = 0; i < m ; i++){
        //     System.out.println(Arrays.toString(pacific[i]));
        // }

        // System.out.println("Atlantic: ");
        // for(int i = 0; i < m ; i++){
        //     System.out.println(Arrays.toString(atlantic[i]));
        // }

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){

                if(pacific[i][j] + atlantic[i][j] == 2){
                    result.add(List.of(i, j));
                }

            }
        }

        return result;
    }


    private void dfs(int r, int c, int prevHeight, int[][] heights, int[][] ocean){

        if(outOfBounds(r, c, heights)){
            return;
        }

        // visited or connected to ocean
        if(ocean[r][c] == 1){
            return;
        }

        if(heights[r][c] < prevHeight){
            return;
        }

        ocean[r][c] = 1;

        for(int[] dir : directions){
            dfs(r + dir[0], c + dir[1], heights[r][c], heights, ocean);
        }

    }

    private boolean outOfBounds(int r, int c, int[][] heights){

        return ( r < 0 || r >= heights.length || c < 0 || c >= heights[0].length );

    }
}
