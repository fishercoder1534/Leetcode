package com.fishercoder.solutions.firstthousand;

public class _790 {
    public static class Solution1 {
        int mod = (int) (Math.pow(10, 9) + 7);

        public int numTilings(int n) {
            if (n <= 2) {
                return n;
            }
            long[] dp = new long[n + 1];
            dp[0] = 1;
            dp[1] = 1;
            dp[2] = 2;
            for (int i = 3; i <= n; i++) {
                dp[i] = (dp[i - 1] * 2 + dp[i - 3]) % mod;
            }
            return (int) dp[n];
        }
    }
}
