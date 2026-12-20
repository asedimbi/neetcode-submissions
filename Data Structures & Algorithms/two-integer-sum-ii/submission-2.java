class Solution {
    public int[] twoSum(int[] numbers, int target) {

        //elements are sorted.
        // if we move right, sum should increase

        //no need of moving forward if sum has crossed target, but was not equal
        //start with someother element

         //or decrement by left element

        int left = 0;
        int right = numbers.length - 1;

        while(left < right){ //

            int sum = numbers[left] + numbers[right];

            if(sum == target){
                return new int[]{left + 1, right + 1};
            } else if(sum > target){
                right--;
            } else if(sum < target){
                left++;
            }

        }

        return new int[]{-1, -1};
        
    }
}
