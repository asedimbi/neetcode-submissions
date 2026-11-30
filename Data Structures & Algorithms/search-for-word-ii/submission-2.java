        /*

                    b

            c       a       d

                    e
        */


// class Solution {

//     public List<String> findWords(char[][] board, String[] words) {

//         List<String> result = new ArrayList<>();

//         for(String word : words){
//             // System.out.println("*****************************************************");
//             // System.out.println("Chekcing for word : " + word);
//             if(findWord(board, word)){
//                 result.add(word);
//                 // System.out.println("Found : " + word);
//                 // System.out.println("*****************************************************");
//                 // System.out.println();
//             }else{
//                 // System.out.println("Word Not Found : " + word);
//                 // System.out.println("*****************************************************");
//                 // System.out.println();
//             }
//         }

//         return result;
//     }

    
//     private boolean findWord(char[][] board, String word){

//         int m = board.length, n = board[0].length;

//         boolean[][] visited = new boolean[m][n]; //init visited as grid of all false values;
//         //backtracing will clear the unmatch paths

//         for(int i = 0; i < m; i++){
//             for(int j = 0; j < n; j++){
                
//                 if(dfsMatch(i, j, 0, word, board, visited)){
//                     return true;
//                 }
//                 //else move to next cell
//                 //check if we have match 
//             }
//         }

//         //no where we have a starting point
//         //or
//         //none of starting points have the same sequence
//         return false;
//     }

//     private boolean dfsMatch(int i, int j, int charIndex, String word, char[][] board, 
//         boolean[][] visited){

//         // System.out.print(i + "  " + j + " SubWord: " + word + " charIndex: " + charIndex + "   ");

//         if (!inBounds(i, j, board.length, board[0].length)
//             || visited[i][j]
//             || board[i][j] != word.charAt(charIndex)) {
//         return false;
//         }
            
//         // Matched the last character
//         if (charIndex == word.length() - 1) {
//             return true;
//         }

//         // Mark
//         visited[i][j] = true;

//         // Explore
//         boolean found =
//             dfsMatch(i - 1, j, charIndex + 1, word, board, visited)
//             || dfsMatch(i + 1, j, charIndex + 1, word, board, visited)
//             || dfsMatch(i, j - 1, charIndex + 1, word, board, visited)
//             || dfsMatch(i, j + 1, charIndex + 1, word, board, visited);

//         // Unmark — backtrack
//         visited[i][j] = false;

//         return found;
//     }

//     private boolean inBounds(int i, int j, int m, int n){
//         return i >= 0 && i < m && j >= 0 && j < n;
//     }
// }



//Time limit reached because of not using Trie

// below is the corrected solution

class Solution {

    private static class TrieNode {
        String word;
        Map<Character, TrieNode> children = new HashMap<>();
    }

    private void insert(TrieNode root, String word) {

        TrieNode node = root;

        for (char c : word.toCharArray()) {
            node = node.children.computeIfAbsent(
                c, key -> new TrieNode()
            );
        }

        node.word = word;
    }

    public List<String> findWords(char[][] board, String[] words) {

        List<String> result = new ArrayList<>();
        TrieNode root = new TrieNode();

        // Build Trie
        for (String word : words) {
            insert(root, word);
        }

        int m = board.length;
        int n = board[0].length;

        boolean[][] visited = new boolean[m][n];

        // Search the board
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dfs(i, j, board, visited, root, result);
            }
        }

        return result;
    }

    private void dfs(int i, int j, char[][] board,
                     boolean[][] visited, TrieNode node,
                     List<String> result) {

        if (i < 0 || i >= board.length
                || j < 0 || j >= board[0].length
                || visited[i][j]) {
            return;
        }

        char c = board[i][j];

        TrieNode next = node.children.get(c);

        // No matching prefix
        if (next == null) {
            return;
        }

        // Found a complete word
        if (next.word != null) {
            result.add(next.word);
            next.word = null;
        }

        // Mark
        visited[i][j] = true;

        // Explore
        dfs(i - 1, j, board, visited, next, result);
        dfs(i + 1, j, board, visited, next, result);
        dfs(i, j - 1, board, visited, next, result);
        dfs(i, j + 1, board, visited, next, result);

        // Backtrack
        visited[i][j] = false;

        // Prune exhausted Trie branches
        if (next.children.isEmpty() && next.word == null) {
            node.children.remove(c);
        }
    }
}
