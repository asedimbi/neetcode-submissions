/*
                         []                                    is target reached? no, continue
                                                               is target exceeded? return (negative, 0, 1 are not included)
                                                               (sum) will always be increasing
                                                               [2,5,6,9] - pick curr ele or not
            [2]                          []                     
        [2+5]  [2+2]   


// base condition
if target reached, add list to result
if target exceeded, return

//at each decision step
include curr ele to list
a) do not increment index for next step 2+2, 2+2+2, 2+2+5
b) increament index for next step to take the next ele (2+5), 2+5+5, 2+5+6

exclude curr ele from list
a) increment index for next step to take next ele (5)
b) 

send sum at each call


*/
class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        
        Set<List<Integer>> result = new HashSet<>();
        List<Integer> combo = new ArrayList<>();
        int sum = 0, index = 0;

        backtrack(combo, sum, target, index, nums, result);

        return new ArrayList<>(result);
    }

    private void backtrack(List<Integer> combo, int sum, int target, int index,
        int[] nums, Set<List<Integer>> result){

            // System.out.println(combo);

            //base condition
            if(sum == target){
                result.add(new ArrayList<>(combo));
                // System.out.println("Result : "+ result);
                return;
            } else if (sum > target) {
                return;
            } else if (index == nums.length){
                return;
            }



            //include
            int ele = nums[index];
            combo.add(ele);
            //case 1 call with same index
            backtrack(combo, sum + ele, target, index, nums, result);
            //case 2 call with index incremented
            backtrack(combo, sum + ele, target, index + 1, nums, result);

            //exclude
            combo.remove(combo.size() - 1);
            backtrack(combo, sum, target, index + 1, nums, result);

        }
}
