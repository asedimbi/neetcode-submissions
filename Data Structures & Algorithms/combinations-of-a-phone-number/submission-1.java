/*

2 - abc
3 - def
4 - ghi
5 -  

9 - wzyz
put them in a map


"35" -> 

3 -> [d, e, f]
5 -> [j, k, l]

permutations or combination

_ , _
at a digit s[0] -> we have 3 or 4 choises
we loop over them:

        we pick one choise and explore
        at a digit s[1] -> we have 3 or 5 choises
        we pick one and explore futher

//undo
we remove our choise
                                                                                   
*/
class Solution {
    public List<String> letterCombinations(String digits) {

        

        List<String> result = new ArrayList<>();
        StringBuilder sb = new StringBuilder();

        if(digits.length() == 0){
            return new ArrayList<>();
        }

        Map<Character, String> keypad = new HashMap<>();
        
        keypad.put('2', "abc");
        keypad.put('3', "def");
        keypad.put('4', "ghi");
        keypad.put('5', "jkl");
        keypad.put('6', "mno");
        keypad.put('7', "pqrs");
        keypad.put('8', "tuv");
        keypad.put('9', "wxyz");

        backtrack(0, sb, digits, keypad, result);

        return result;
        
    }


    private void backtrack(int index, StringBuilder sb, String digits, Map<Character, String> keypad, List<String> result){

        // Success
        if(sb.length() == digits.length()){
            result.add(sb.toString());
            return;
        }

        // Failure or out of bounds
        if(index >= digits.length()){
            return;
        }

        // Choises
        String pad = keypad.getOrDefault(digits.charAt(index), "");
        for(char c : pad.toCharArray()){

            // Choose
            sb.append(c);

            // Explore
            backtrack(index + 1, sb, digits, keypad, result);

            // Undo
            sb.deleteCharAt(sb.length() - 1);

        }

    }
}
