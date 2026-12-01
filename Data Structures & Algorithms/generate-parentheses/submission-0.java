/*

valid paramthesis pair

(), (()), ()(())
never should a pair be )(

bad approach. you could generate every combo and check if it is valid.

good apporach. generate only valid combos.

empty string is not in output

consider 2 size. you have to fill both seats. you cannot do less than 2 combos
This is like valid permutations.

                                   .                                             
                    (                                )         -> odd number sizes, you cannot start with closing )                 
            ((            ()                    )(          )) -> even num sizes, 

no. 
anytime we have an invalid pair, we could just return

invalidity can be our base condition. 

n = 3 ==> size = 6
                                     .                                             
                 (                                         )       -send a stack                 
            ((                      ()                                                             
         (((                  (()           ()(   ())-> stack empty return                                                              
    ((((    ((()        (()(    (())      ()((  ()()
  ((((( (((()  ((()( ((())                                                                  
 ((((((                                                                                 
                                                                                  
                                                                                  
                                                                                  
                                                                                  

  when ele = closing )
  if stack is empty. return
  else if we pop, and we get ( then it is valid. continue

  when ele is open (
  keep adding to stack
  if we reached length, and stack is not empty, return


so before calling next backtrack,
we do a stack pop check if ele is closing bracket


*/
class Solution {
    public List<String> generateParenthesis(int n) {

        List<String> result = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        Stack<String> stk = new Stack<>();

        backtrack(sb, stk, n*2, result);

        return result;
        
    }


    private void backtrack(StringBuilder sb, Stack<String> stk, int n, List<String> result){

        

        // Success
        if (sb.length() == n && stk.isEmpty()) {
            result.add(sb.toString());
            // System.out.println("SB : " + sb.toString() + "    Stack : " + stk.toString());
            return;
        }

        // Failure
        if (sb.length() >= n) {
            return;
        }

        // Choice 1: Opening bracket
        sb.append("(");
        stk.push("(");

        backtrack(sb, stk, n, result);

        // Undo both changes
        sb.deleteCharAt(sb.length() - 1);
        stk.pop();

        // Choice 2: Closing bracket
        if (!stk.isEmpty()) {

            sb.append(")");
            stk.pop();

            backtrack(sb, stk, n, result);

            // Undo both changes
            sb.deleteCharAt(sb.length() - 1);
            stk.push("(");
        }

    }
}
