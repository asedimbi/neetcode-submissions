class Solution {
    public int numDecodings(String s) {

        int n = s.length();
        int[] dp = new int[n + 1];

        dp[0] = 1;
        dp[1] = s.charAt(0) == '0' ? 0 : 1;

        for (int i = 2; i <= n; i++) {

            int single = s.charAt(i - 1) - '0';

            int pair = Integer.parseInt(s.substring(i - 2, i));

            // Decision 1: Decode the last digit alone
            if (single >= 1 && single <= 9) {
                dp[i] += dp[i - 1];
            }

            // Decision 2: Decode the last two digits together
            if (pair >= 10 && pair <= 26) {
                dp[i] += dp[i - 2];
            }
        }

        return dp[n];
    }
}