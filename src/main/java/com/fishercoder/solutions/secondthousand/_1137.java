package com.fishercoder.solutions.secondthousand;

public class _1137 {
    public static class Solution1 {
        public int tribonacci(int n) {
            if (n == 0 || n == 1) {
                return n;
            }
            if (n == 2) {
                return 1;
            }
            int prev1 = 0;
            int prev2 = 1;
            int prev3 = 1;
            for (int i = 3; i <= n; i++) {
                int sum = prev1 + prev2 + prev3;
                prev1 = prev2;
                prev2 = prev3;
                prev3 = sum;
            }
            return prev3;
        }
    }

    public static class Solution2 {
        /**
         * My completely original solution:
         * We only need an array of length of 4, because we only need to maintain the last three elements to get to the next tribonacci number.
         * This is the most efficient solution both in terms of space and time complexity.
         */
        public int tribonacci(int n) {
            int[] dp = new int[]{0, 1, 1, 0};
            for (int i = 3; i <= n; i++) {
                int next = dp[0] + dp[1] + dp[2];
                dp[i % 3] = next;
            }
            return dp[n % 3];
        }
    }
}
