/*

if we chose house 1, then we cannot choose last house.
if we did not choose hose 1, then we are allowed to choose last house.

rest of them are going to be the same as before?

dp[0] //house1 = nums[1]
dp[1] //house2
if(nums[0] > nums[1]){
    choose house 1 and skip house 2
    remember house 1 was chosen.
}

at house n, if house 1 was chosen, skip
else take house n

*/
class Solution {
    public int rob(int[] nums) {

        if(nums.length == 1){
            return nums[0];
        }

        return Math.max(robLinear(nums, 0, nums.length - 1), robLinear(nums, 1, nums.length));
                
    }

    public int robLinear(int[] nums, int start, int end) {

        int prev2 = 0;
        int prev1 = 0;

        for (int i = start; i < end; i++) {

            int curr = Math.max(prev2 + nums[i], prev1);

            prev2 = prev1;
            prev1 = curr;
        }

        return prev1;
    }
}
