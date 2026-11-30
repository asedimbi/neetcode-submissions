//primitive int array.
        // could be empty. 

        //all subsets - includes [] and [1,2,3] 

        // []
        // [1]       [2]      [3]
        // [1,2]
        // [1,3]     [2, 3]   
        // [1,2,3]

        /*
                                     []                                             [(1),2,3]   deci: include curr ele or exclude
                       [1]                            []                        
                [1,2]        [1]               [2]             []                 [1,(2),3]    deci: include curr ele or exclude
          [1,2,3]   [1,2]   [1,3]  [1]      [2,3]  [2]       [3]  []              [1,2,(3)]    deci: include curr ele or exclude
                                                                 
                                                      
        start with an empty list
        restult = [[],   ]

        
        for each ele in the nums
            if(we are at last of nums){
                add currList to the result;
                return
            }

            //include
            currList.add(ele)
            process(currList copy, remaining nums)

            //remove ele from currList
            currList.remove(ele)
            process(currList copy, remaining nums)

        */

        //

class Solution {

    // private final List<List<Integer>> result = new ArrayList<>(); // If solution class is called twice,
    //previous result will remain. so do not define here

    public List<List<Integer>> subsets(int[] nums) {
        
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> subset = new ArrayList<>();
        backtrack(subset, nums, 0, result);

        return result;
        
    }

    private void backtrack(List<Integer> subset, int[] nums, int index, List<List<Integer>> result){

        // System.out.println(subset);

        //base condition
        if(nums.length == index){
            result.add(new ArrayList<>(subset)); 
            //since DFS, we reach one solution first and then only the list changes
            // System.out.println("result : " + result);
            return;
        }

        int ele = nums[index];

        //include
        subset.add(ele);
        // backtrack(new ArrayList<>(subset), nums, index+1);
        backtrack(subset, nums, index + 1, result); //no need to create copies here

        //exclude
        subset.remove(subset.size() - 1); //prefer to remove by index
        // backtrack(new ArrayList<>(subset), nums, index+1); //no need to create copies here
        backtrack(subset, nums, index + 1, result);

    }

    /*
    call 1:   ([], [1,2,3], 0)
              3 != 0 

              ele = 1
              [1]
              backtrack([1], [1,2,3], 1)

              []
              backtrack([], [1,2,3], 1)

    call 1.1:   ([1], [1,2,3], 1)
            3 != 1 

            ele = 2
            [1,2]
            backtrack([1,2], [1,2,3], 2)

            [1]
            backtrack([1], [1,2,3], 2)

    call 1.2:   ([], [1,2,3], 1)
            3 != 1 

            ele = 2
            [2]
            backtrack([2], [1,2,3], 2)

            []
            backtrack([], [1,2,3], 2)


    */
}
