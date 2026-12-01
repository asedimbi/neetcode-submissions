/*
abcdeffedcba


backtrack:
    [a], backtrack([a], index + 1, bcdeffedcba)

undo
backtrack([], index + 1,  )

*/


class Solution {
    public List<List<String>> partition(String s) {
        
        List<List<String>> result = new ArrayList<>();
        List<String> combo = new ArrayList<>();

        backtrack(combo, 0, s, result);

        return result;

    }

    private void backtrack(List<String> combo, int start, String s, List<List<String>> result){

        //Success
        if(start == s.length()){
            result.add(new ArrayList<>(combo));
            return;
        }

        // Explore possible substrings
        for(int end = start; end < s.length(); end++){

            // Pruning
            if(!isPalindrome(s, start, end)){
                continue;
            }

            // Choose
            combo.add(s.substring(start, end + 1));

            // Explore
            backtrack(combo, end + 1, s, result);

            // Undo
            combo.remove(combo.size() - 1);

        }

    }



    private boolean isPalindrome(String s, int left, int right) {

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }
}
