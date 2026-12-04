/**
if we start on the edges, and pick Os as the starting points.

if we mark all the connected components from the Os on edges as "edgeConnected true"
all the Os that are not edge connected, in the interior of the grid can be flipped to X

movement is up down left right. no diagonal
no need to return anything. in place flip to X

bfs would be ok? 
*/

class Solution {

    private static final int[][] directions = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};

    public void solve(char[][] board) {
        
        int m = board.length, n = board[0].length;

        Queue<int[]> oEdgeCells = new ArrayDeque<>();


        for(int i = 0; i < m; i++){ //mark Os as Es in col left and col right 
            if(board[i][0] == 'O'){
                board[i][0] = 'E';
                oEdgeCells.offer(new int[]{i, 0});
            }

            if(board[i][n-1] == 'O'){
                board[i][n-1] = 'E';
                oEdgeCells.offer(new int[]{i, n-1});
            }
        }

        for(int j = 1; j < n-1; j++){ //mark Os as Es in row top and row bottom. corner cells are marked already 
            if(board[0][j] == 'O'){
                board[0][j] = 'E';
                oEdgeCells.offer(new int[]{0, j});
            }

            if(board[m-1][j] == 'O'){
                board[m-1][j] = 'E';
                oEdgeCells.offer(new int[]{m-1, j});
            }
        }

        int currLevelLen = oEdgeCells.size();

        //Do multi BFS and mark any O adjacent to E as E
        while(!oEdgeCells.isEmpty()){

            int[] cell = oEdgeCells.poll();
            int r = cell[0], c = cell[1];
            currLevelLen--;

            for(int[] dir : directions){
                int row = r + dir[0], col = c + dir[1];

                if(inBounds(row, col, m, n) && board[row][col] == 'O'){
                    board[row][col] = 'E';
                    oEdgeCells.offer(new int[]{row, col});
                }

            }

            if(currLevelLen == 0){
                currLevelLen = oEdgeCells.size();
            }
        }

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == 'O'){
                    board[i][j] = 'X';
                }
            }
        }

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == 'E'){
                    board[i][j] = 'O';
                }
            }
        }


    }

    private boolean inBounds(int r, int c, int m, int n){
        return (r > 0 && r < m-1 && c > 0 && c < n-1);
    }
}
