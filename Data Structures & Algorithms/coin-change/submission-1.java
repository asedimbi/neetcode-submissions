/*
[1 , 2, 5]
min coins needed to make 11

= min{
    1(5) + mincoins needed for 11-5
    1(2) + mincoins needed for 11-2
    1(1) + mincoins needed for 11-1
}

can do top down memo.

but bottom up is better

we know 
mincoins to make 1 -> 1(1)
mincoins to make 2 -> 1(2)
mincoins to make 5 -> 1(5)
mincoins to make 3 = for(denom : denominations){
                        if(denom < target)
                            min = Math.min(mincoins[denom] + mincoins[target - denom], currMin)
                    }

*/

class Solution {
    public int coinChange(int[] coins, int amount) {

        int[] dp = new int[amount + 1];

        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for(int i = 1; i < amount + 1; i++){

            for(int coin : coins){
                if(coin <= i && dp[i - coin] != Integer.MAX_VALUE){
                    dp[i] = Math.min(dp[i], dp[i - coin] + 1);
                }    
            }

        }

        return dp[amount] == Integer.MAX_VALUE 
                                ? -1 : dp[amount];
        
    }
}
