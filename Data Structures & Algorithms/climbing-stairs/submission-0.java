/*

Step	            Answer
----                ------
State	            Number of ways to reach step i
Decisions	        Arrive from i - 1 or i - 2
Recurrence	        dp[i-1] + dp[i-2]
Base cases	        dp[1] = 1, dp[2] = 2
Computation order	Bottom-up
Return	            dp[n]
Optimization	    Two previous values are enough. no need of full table from i=0 to n

*/
class Solution {
    public int climbStairs(int n) {

        int prev1 = 1; //dp[0]
        int prev2 = 1; //dp[1]

        for(int i = 2; i <= n; i++){

            int curr = prev1 + prev2;

            prev2 = prev1;
            prev1 = curr;

        }
        
        return prev1;

    }
}
