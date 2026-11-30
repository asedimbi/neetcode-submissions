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
        
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> combo = new ArrayList<>();
        int sum = 0, index = 0;

        backtrack(combo, sum, target, index, nums, result);

        return result;
    }

    private void backtrack(List<Integer> combo, int sum, int target, int index,
        int[] nums, List<List<Integer>> result){

            // System.out.println(combo);

            // Base conditions
            if (sum == target) {
                result.add(new ArrayList<>(combo));
                return;
            }

            if (sum > target || index == nums.length) {
                return;
            }

            //Include and Stay at index
            int ele = nums[index];
            combo.add(ele);
            backtrack(combo, sum + ele, target, index, nums, result);

            //Exclude and Advance to next index
            combo.remove(combo.size() - 1);
            backtrack(combo, sum, target, index + 1, nums, result);

        }
}
