/*

Step	            Answer
----                ------
State	            min cost to reach step i
Decisions	        go to i + 1 or i + 2 floor. meaning we can arrive from i-1 or i-2 floor
Recurrence	        if we know dp[i-1] and dp[i-2], we would choose the cheaper one
                    dp[i] = cost[i] + min(dp[i-1], dp[i-2])
Base cases	        we can start from floor 0 or floor 1. so we know dp[0], dp[1]. hence dp[2] can be calc.
Computation order	Bottom-up
Return	            dp[n]
Optimization	    Two previous values are enough. no need of full table from i=0 to n

*/

class Solution {
    public int minCostClimbingStairs(int[] cost) {

        int prev2 = cost[0];
        int prev1 = cost[1];

        for(int i = 2; i < cost.length; i++){

            int curr = cost[i] + Math.min(prev1, prev2);
            prev2 = prev1;
            prev1 = curr;
        }

        return Math.min(prev1, prev2);
        
    }
}
