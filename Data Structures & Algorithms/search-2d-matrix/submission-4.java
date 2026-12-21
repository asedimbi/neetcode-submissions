/*

m x n 2D int
target

asc, can have duplicates

[1 ...... 10]
[>10 ........ k]
[>k ........... ]

intuition:
first column is like a sorted array.
find mid in the column.

then find mid in the row of mid or before mid

*/
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        //1. find row to search
        int n = matrix.length; //rows
        int m = matrix[0].length; //cols

        int l = 0;
        int r = n - 1; //rows

        int midRow = 0, midCol = 0;

        while( l <= r ){

            midRow = l + (r - l) / 2;

            if( matrix[midRow][0] == target){
                return true;
            } else if ( matrix[midRow][0] < target ){

                if( matrix[midRow][m - 1] < target) {
                    l = midRow + 1;
                } else {
                    break;
                }

            } else {
                r = midRow - 1;
            }

        }

        //2. search within the selected midRow

        l = 0;
        r = m - 1; //cols

        while (l <= r) {

            midCol = l + (r - l) / 2;

            if( matrix[midRow][midCol] == target ) {
                return true;
            } else if ( matrix[midRow][midCol] < target ) {
                l = midCol + 1; 
            } else {
                r = midCol - 1;
            }

        }

        return false; 
        
    }
}
