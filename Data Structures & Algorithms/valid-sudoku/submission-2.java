class Solution {
    public boolean isValidSudoku(char[][] board) {

        //rows
        for(char[] row : board){
            if(!isValid(row)){
                return false;
            }
        }

        //columns?
        for(int j = 0; j < board[0].length; j++){

            char[] arr = new char[board.length];

            for(int i = 0; i < board.length; i++){
                arr[i] = board[i][j];
            }

            if(!isValid(arr)){
                return false;
            }
        }
        
        //grid
        for (int r = 0; r < 9; r += 3) {
            for (int c = 0; c < 9; c += 3) {

                char[] arr = new char[9];
                int index = 0;

                for (int i = r; i < r + 3; i++) {
                    for (int j = c; j < c + 3; j++) {
                        arr[index++] = board[i][j];
                    }
                }

                if (!isValid(arr)) {
                    return false;
                }
            }
        }

    return true;  
    }

    private boolean isValid(char[] arr) {

        Set<Character> seen = new HashSet<>();

        for (char c : arr) {

            if (c == '.') {
                continue;
            }

            if (!seen.add(c)) {
                return false;
            }
        }

        return true;
    }
}
