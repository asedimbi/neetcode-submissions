/*

subsets I 
we traversed as backtracking.

at every step we took a decision
- take the element and proceed to next index
- skip the element and proceed to next index

works when elements are unique.

if we have duplicates, 
we can probably do sorting, and skip same elements like we did with combination sum 2

or we could keep a visited and mark all the same numbers as visited not just the current index?

we cannot skip same elemets.
if we have 1,1,1,2

we should have [1, 1, 1] sub set.
 
lets see an iteration   [1,2,1]

                           []                                                   
             [1]                                   []                                
     [1,2]         [1]                        [2]         []                                        
    [1,2,1] [1,2] [1,1] [1]               [2,1]  [2]   [1]   []                                              
                           []                                                   
              [7]                          []                                      
          [7,7]   [7]                   [7]   []                                           
                                                                              

lets see an iteration  sorted  [1,1,2]
                           []                                                   
             [1]                                   []                                
     [1,1]         [1]                        [1]X         []                                        
    [1,1,2] [1,1] [1,2] [1]               [1,2]X  [1]X   [2]   []      

we can skip same numbers
*/
class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> combo = new ArrayList<>();

        Arrays.sort(nums);

        backtrack(combo, 0, nums, result);

        return result;
        
    }

    private void backtrack(List<Integer> combo, int index, int[] nums, List<List<Integer>> result){

        //base conditions
        if(index == nums.length){
            result.add(new ArrayList<>(combo));
            return;
        }

        if(index > nums.length){
            return;
        }

        //expore diff choises

        //include
        int ele = nums[index];
        combo.add(ele);

        //explore
        backtrack(combo, index + 1, nums, result);

        //undo or remove
        combo.remove(combo.size() - 1);

        //Deduplicate
        while(index + 1 < nums.length && ele == nums[index + 1])
            index++;

        //explore other choises
        backtrack(combo, index + 1, nums, result);

    }

}
