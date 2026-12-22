package com.fishercoder.solutions.firstthousand;

public class _62 {
    public static class Solution1 {
        /**
         * A classic 2-D DP question, use a 2d array: the first row and the first column need to be
         * initialized to be 1 since there's only one way to reach every position in the first row and
         * the first column: either from left or top.
         */
        public int uniquePaths(int m, int n) {
            int[][] dp = new int[m][n];
            for (int i = 0; i < m; i++) {
                dp[i][0] = 1;
            }
            for (int j = 0; j < n; j++) {
                dp[0][j] = 1;
            }
            for (int i = 1; i < m; i++) {
                for (int j = 1; j < n; j++) {
                    dp[i][j] = dp[i - 1][j] + dp[i][j - 1];
                }
            }
            return dp[m - 1][n - 1];
        }
    }
}
