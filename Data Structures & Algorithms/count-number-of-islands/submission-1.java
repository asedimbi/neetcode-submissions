/*
This is a 2D matrix. but the traversal is like a graph

We are essentially trying to find the number of connected components

Careful:
array indexes out of bounds when traversing
visited nodes - global visited

have to initiate a dfs or bfs multiple times. once
per component

input is a char grid 0 and 1. but that is ok

*/
class Solution {

    private final int[][] dir = {{-1,0}, {1,0}, {0,-1}, {0, 1}}; 

    public int numIslands(char[][] grid) {

        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        int components = 0;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){

                if(!visited[i][j] && grid[i][j] == '1'){
                    dfs(i, j, grid, visited);
                    components++;
                }

            }
        }

        return components;    
    }

    private void dfs(int r, int c, char[][] grid, boolean[][] visited){

        //check bounds
        if( r < 0 || r >= grid.length || 
            c < 0 || c >= grid[0].length ){
            return;
        }

        if(visited[r][c] || grid[r][c] == '0'){
            return;
        }

        visited[r][c] = true;

        for(int[] d : dir){
            dfs(r + d[0], c + d[1], grid, visited);
        }
        
    }

}
