/*
The main diff with combination sum 1 and sum 2 probs is 
the first one lets to reuse numbers
second one does not.

so, for combo sum 2, just take the ele and move forward
or, do not take the ele and move forward.

you cannot stay at the index and resue an ele.

duplicates can exist in the input candidates.
but because we are moving with respect to indexes, and we are 
considering each ele as a dfs tree node, we dont need to bother

every ele is used only once.

but for the output, this might cause some duplicates.
we could get 1,2,5 in one sequence
and could get 2,1,5 in a diff sequnce.

what if we sort the given ints, in that way if we have
1,2,2,2,5,5
we will get only
1,2,5 path every time for target 8. and output can be excluded as a set.


*/
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {

        Arrays.sort(candidates); //?

        List<List<Integer>> result = new ArrayList<>();
        List<Integer> combo = new ArrayList();

        int sum = 0, index = 0;

        backtrack(combo, sum, target, index, candidates, result);

        return result;
        
    }


    private void backtrack(List<Integer> combo, int sum, int target, int index,
    int[] sortedNums, List<List<Integer>> result){

        //base conditions
        if(sum == target){
            result.add(new ArrayList<>(combo));
            return;
        }

        if(sum > target || index >= sortedNums.length){
            return;
        }

        // // Additional pruning because input is sorted
        // if (sum + sortedNums[index] > target) {
        //     return;
        // }


        //inlcude and advance
        int ele = sortedNums[index];
        combo.add(ele);
        backtrack(combo, sum + ele, target, index + 1, sortedNums, result);

        //undo include
        combo.remove(combo.size() - 1);


        // Skip consecutive duplicates
        while (index + 1 < sortedNums.length &&
            sortedNums[index] == sortedNums[index + 1]) {
            index++;
        }

        //advance
        backtrack(combo, sum, target, index + 1, sortedNums, result);

    }
}


/*
===================================================================
===================================================================

Complete backtrack template


-------------------------------------------------------------------

void backtrack(...) {

    // 1. Success condition
    if (isValidResult) {
        result.add(new ArrayList<>(current));
        return;
    }

    // 2. Termination conditions
    if (isOutOfBounds || isInvalidState) {
        return;
    }

    // 3. Pruning
    if (noValidResultIsPossible) {
        return;
    }

    // 4. Choose (include)
    current.add(element);

    // 5. Explore
    backtrack(...);

    // 6. Undo the choice
    current.remove(current.size() - 1);

    // 7. Skip duplicate decisions (if applicable)
    while (nextElementIsDuplicate) {
        index++;
    }

    // 8. Explore alternative (exclude)
    backtrack(...);
}

-------------------------------------------------------------------

===================================================================
===================================================================

*/
