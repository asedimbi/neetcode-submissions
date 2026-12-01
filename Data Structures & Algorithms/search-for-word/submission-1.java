/*
                                                                 
                             C                                    
                                                                 
                        A    A    T                                
                                                                 
                             A                                    
                                                                 

This is like a dfs search


for i in m
  for j in n
     
     dfs()
        checkbounds();

            if board [i][j] !== start of the word
                then return
            else
                return dfs(left) || dfs(right) || dfs(up) || dfs(down)
     
                             C                                    
                                                                 
                        A    A    T                                
                                                                 
                             B                               


CABAT -> should return false. 
so we should keep track of visited.

we should also let go of a visited node, if we finished exploring

this is a backtracking

*/

class Solution {
    public boolean exist(char[][] board, String word) {

        int m = board.length;
        int n = board[0].length;

        // Pruning - check for impossible to satisfy cases
        if (word.length() > m * n) {
            return false;
        }
        
        boolean[][] visited = new boolean[m][n]; //int a [m][n] grid of false;

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){

                if(backtrack(i, j, 0, word, board, visited))
                    return true;
            
            }
        }

        return false;
    }

    private boolean outOfBounds(int i, int j, int m, int n){
        return i < 0 || i >= m || j < 0 || j >= n;
    }

    private boolean backtrack(int i, int j, int charIndex, String word, char[][] board, boolean[][] visited){

        // System.out.println(i + " " + j + " " + charIndex + " " + word);

        //failure or outofbounds
        if(charIndex >= word.length() 
            || outOfBounds(i,j,board.length,board[0].length) 
            || visited[i][j]
            || board[i][j] != word.charAt(charIndex)
            ){
            return false;
        }

        //success
        if(charIndex + 1 == word.length()){
            //found all chars so far. so return true;
            return true;
        }
        
        //this is like including the word for next step
        visited[i][j] = true;
        
        //choises
        
        //explore other choises
        boolean found = backtrack(i+1, j, charIndex + 1, word, board, visited)
            || backtrack(i-1, j, charIndex + 1, word, board, visited)
            || backtrack(i, j+1, charIndex + 1, word, board, visited)
            || backtrack(i, j-1, charIndex + 1, word, board, visited);

        //undo
        visited[i][j] = false;
        return found;

    }
}
