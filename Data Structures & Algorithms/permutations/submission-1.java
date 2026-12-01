/*
permutations does not allow duplicates

the idea instead is to make all different arrangements

imagine 3 seats and 3 guests

keeping guest 1 in chair 1
chair 2 can have guest 2
      chair 3 can have guest 3

chair 2 can have guest 3
      chair 3 can have guest 2

chairs are here tree nodes

                                     ()
                        1             2              3
                     2     3        1   3          1   2
                   3         2    3       1      2        1


//success condition
if we reach the combo size =  nums.length
with all unique elements. 
add to result and return

outof bounds or return conditions
//if index >= nums.length return. should practically not come here

decisions

combo.add(ele at index)
backtrack(combo, rest of elements)

combo.add(ele at index+1)
backtrack(combo, rest of elements)

combo.add(ele at index+2)
backtrack(combo, rest of elements)

...
..
combo.add(ele at index+ nums.length-1)
backtrack(combo, rest of elements)

we can do a for loop. in range of 0 to len of nums
    backtrack()

whats the easiest way to say rest of elements?
i can use ArrayList instead int[] nums, and keep removing used elements.
 but that is keeping so many arraylists in memory
i can send a visited index or nums set and skip the elements. 
 but that is keeping so many visited sets in memory

 lets try array list.

 we cannot remove any permutation by pruning or duplication
 all ele are unique

 and we need all combinations

*/

/* - below works. submitted. but bad usage of memory


class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> currNums = new ArrayList<>();
        for (int num : nums) {
            currNums.add(num);
        }
        List<Integer> permutation = new ArrayList();
        int targetLen = nums.length;

        backtrack(permutation, currNums, result, targetLen);

        return result;
    }

    private void backtrack( List<Integer> permutation, List<Integer> currNums, List<List<Integer>> result, int targetLen){

        //success condition
        if(permutation.size() == targetLen){
            result.add(new ArrayList<>(permutation));
            return;
        }

        //failure or out of bounds
        if(permutation.size() > targetLen || currNums.size() == 0){
            return;
        }

        //choises
        
        for(int ele : currNums){

            //include
            permutation.add(ele);

            ArrayList<Integer> copyNums = new ArrayList<>(currNums);
            copyNums.remove(Integer.valueOf(ele));
            backtrack(permutation, copyNums, result, targetLen);

            //undo
            permutation.remove(permutation.size() - 1);

            //other choises will be called in the next iteration
            
        }

    }
}

*/


/* below is better using a visited boolean
*/


class Solution {
    public List<List<Integer>> permute(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> permutation = new ArrayList<>();
        boolean[] visited = new boolean[nums.length];

        backtrack(permutation, nums, visited, result);

        return result;
    }

    private void backtrack(
            List<Integer> permutation,
            int[] nums,
            boolean[] visited,
            List<List<Integer>> result) {

        // Success condition
        if (permutation.size() == nums.length) {
            result.add(new ArrayList<>(permutation));
            return;
        }

        // Explore all available choices
        for (int i = 0; i < nums.length; i++) {

            if (visited[i]) {
                continue;
            }

            // Choose
            permutation.add(nums[i]);
            visited[i] = true;

            // Explore
            backtrack(permutation, nums, visited, result);

            // Undo
            permutation.remove(permutation.size() - 1);
            visited[i] = false;
        }
    }
}
