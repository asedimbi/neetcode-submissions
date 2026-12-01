/*
n = 5

 __ _Q __ __ __ 
 __ __ __ _Q __ 
 _Q __ __ __ __ 
 __ __ _Q __ __ 
 __ __ __ __ _Q 

_Q _X _X _X _X 
_X _X _Q _X _X 
_X _Q _X _X _X 
_X _X _X _X _X 
_X _X _X __ _X 

board[n][n] = '.' safe [n][n] init with 0s;


//success
if(qNumber == n+1){
    we placed all queens
    result.add(board);
    return; 
}

//failure(if safespots left == 0){
    arrangement is not possible
    return;
}

for queen i=1 to n

choose
1) placeInSafety(board, safe);
    check where unsafe is false, and place board[i][j] = 'Q'
    mark all unsafe positions from here 
      - entire row (r)  mark with qNumber if 0
      - entire column (c) mark with qNumber if 0
      - entire diagonal (r=c) mark with qNumber if 0

Explore
2) backtrack(queenNumber (2),  n, board, unsafe)
   check where unsafe is false, and place board[i][j] = 'Q'
   mark unsafe positions

Undo
3) from safe
    revert to 0 where safe[i][j] = qNumber

*/


/*

a fundamental property of N-Queens:

If we need to place N queens on N rows, and no two queens can occupy the same row, every row must contain exactly one queen.

Therefore, we already know:
Queen	Row	Decision remaining
Queen 1	0	Which column?
Queen 2	1	Which column?
Queen 3	2	Which column?
Queen 4	3	Which column?
Queen 5	4	Which column?

for (int j = 0; j < n; j++) {

    if (safe[row][j] == 0) {

        // Choose

        // Explore next row
        backtrack(row + 1, ...);

        // Undo
    }
}


*/

class Solution {

    public List<List<String>> solveNQueens(int n) {
        
        List<List<String>> result = new ArrayList();
        List<String> board = new ArrayList();
        for(int  i = 0; i < n; i++){
            board.add(".".repeat(n));
        }

        int[][] safe = new int[n][n];

        backtrack(0, n, safe, board, result);

        return result;
    }

    private int safeSpotsLeft(int[][] safe){
        int n = safe.length;
        int count = 0;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(safe[i][j] == 0){
                    count++;
                }
            }
        }

        return count;
    }

    private void placeInSafety( int qNum, int r, int c, int[][] safe, List<String> board){
        int n = safe.length;

        StringBuilder sb = new StringBuilder(".".repeat(n));
        sb.setCharAt(c, 'Q');
        board.set(r, sb.toString());

        markUnsafe(qNum, safe, r, c, n);
    }

    private void markUnsafe(int qNum, int[][] safe, int r, int c, int n) {

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {

                if (i == r || j == c || Math.abs(i - r) == Math.abs(j - c)) {

                    if (safe[i][j] == 0) {
                        safe[i][j] = qNum;
                    }
                }
            }
        }
        
        /* Diagonal both sides extended, row and column both sides extended. all become unsafe
         _X __ _X __ _X 
         __ _X _X _X __ 
         _X _X _Q _X _X 
         __ _X _X _X __ 
         _X __ _X __ _X 
        */

    }


    private void removeQueen(int qNum, int row, int[][] safe, List<String> board){
        int n = safe.length;

        board.set(row, ".".repeat(safe.length));

        //row
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){

                if(safe[i][j] == qNum){
                    safe[i][j] = 0;
                }
            }
        }
    }

    private void backtrack(int row, int n, int[][] safe, List<String> board, List<List<String>> result){

        // Success
        if(row == n){
            result.add(new ArrayList<>(board));
            // System.out.println("board: " + board);
            return; 
        }

        int qNum = row + 1;

        // Choices: columns in the current row
        for(int col = 0; col < n ; col++){

            // Pruning
            if(safe[row][col] != 0){
                continue;
            }


            // choose
            placeInSafety(qNum, row, col, safe, board);

            // Explore
            backtrack(row + 1, n, safe, board, result);

            //undo
            removeQueen(qNum, row, safe, board);
        }

    }
}
