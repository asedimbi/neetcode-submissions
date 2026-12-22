/*
nums = [1, 2, 3, 1]
Output: 4


nums = [2, 7, 9, 3, 1]
Output: 12   // 2 + 9 + 1

is alternate hops the only possible way?
can we not skip a much higher size than 1?
any two adjacent houses should not be robbed.
all houses have non negative money

dp[i] represents max money accumulated by reaching house i
at each house i, we can decide to got to house[i+2]

base cases:  dp[1] = nums[1], dp[2] = nums[2]
dp[3] = case -> you can start at 1 and arrive at 3. which is at least as much as nums[3]
dp[4] = you cannot come from house 3, you can come from any of the prev houses
        so max(house[1], house[2])

looks like we take the aternate houses route only. and the wording in the problem is strange
so dp[i] = nums[i] + dp[i-2];
of dp[i] = nums[i] + max(dp[i-2] to dp[0])? this does not guarantee that each house was reached without touching
neighbors

1. Can we skip more than one house?
Yes. The problem only prohibits robbing adjacent houses. It does not require robbing alternate houses.
nums = [5, 1, 1, 5]


The optimal answer is 5 + 5 = 10, skipping two houses in between.

Therefore, this recurrence alone is insufficient:
dp[i] = nums[i] + dp[i - 2];


It forces you to follow an alternating pattern if dp[i] represents the maximum money obtained by robbing house i.

Your second idea of considering all earlier eligible houses would work with that state definition, but it involves unnecessary computation.
2. Redefine the DP state
Instead of:
dp[i] represents the maximum money accumulated by robbing house i.

Define it as:
dp[i] represents the maximum money that can be robbed from houses 0 through i.

We don't necessarily have to rob house i.


dp[i] = Math.max(nums[i] + dp[i - 2], dp[i - 1]);
      =      max(rob curr house,     or skip curr house);

// Base cases
dp[0] = nums[0];
dp[1] = Math.max(nums[0], nums[1]);


Consider a single-element input and optimize using prev1 and prev2.

*/


class Solution {
    public int rob(int[] nums) {

        if(nums.length == 0){
            return 0;
        } else if (nums.length == 1){
            return nums[0];
        }

        int prev2 = nums[0];
        int prev1 = Math.max(nums[0], nums[1]);

        for(int i = 2; i < nums.length; i++) {

            int curr = Math.max(prev2 + nums[i], prev1);
            prev2 = prev1;
            prev1 = curr;

        }

        return prev1;
        
    }
}
