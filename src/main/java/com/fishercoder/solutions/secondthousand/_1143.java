package com.fishercoder.solutions.secondthousand;

public class _1143 {
    public static class Solution1 {
        /**
         * credit: https://leetcode.com/problems/longest-common-subsequence/solution/
         * <p>
         * Recall that there are two different techniques we can use to implement a dynamic programming solution; memoization and tabulation.
         * <p>
         * Memoization is where we add caching to a function (that has no side effects). In dynamic programming, it is typically used on recursive functions for a top-down solution that starts with the initial problem and then recursively calls itself to solve smaller problems.
         * Tabulation uses a table to keep track of subproblem results and works in a bottom-up manner: solving the smallest subproblems before the large ones, in an iterative manner. Often, people use the words "tabulation" and "dynamic programming" interchangeably.
         * <p>
         * For most people, it's easiest to start by coming up with a recursive brute-force solution and then adding memoization to it. After that, they then figure out how to convert it into an (often more desired) bottom-up tabulated algorithm.
         */
        public int longestCommonSubsequence(String text1, String text2) {
            if (text1 == null || text1.length() == 0 || text2 == null || text2.length() == 0) {
                return 0;
            }
            int m = text1.length();
            int n = text2.length();
            int[][] dp = new int[m + 1][n + 1];
            for (int i = 0; i < m; i++) {
                for (int j = 0; j < n; j++) {
                    dp[i][j] = -1;
                }
            }
            return topDownRecursiveSolve(dp, 0, 0, text1, text2);
        }

        private int topDownRecursiveSolve(int[][] dp, int i, int j, String text1, String text2) {
            if (dp[i][j] != -1) {
                return dp[i][j];
            }
            // option1: we don't include text1.charAt(i) in the optimal solution
            int option1 = topDownRecursiveSolve(dp, i + 1, j, text1, text2);
            // option2: we do include text1.charAt(i) in the optimal solution as long as a match in
            // text2 at or after j does exist
            int firstOccurence = text2.indexOf(text1.charAt(i), j);
            int option2 = 0;
            if (firstOccurence != -1) {
                option2 = 1 + topDownRecursiveSolve(dp, i + 1, firstOccurence + 1, text1, text2);
            }
            dp[i][j] = Math.max(option1, option2);
            return dp[i][j];
        }
    }

    public static class Solution2 {
        /**
         * There's a classic template to solve this classic LCS (Longest Common Subsequence) problem:
         * dp[i][j] represents the length of the longest common subsequence between the first i characters of text1 and the first j characters of text2.
         */

        /**
         * How to read the indices:
         * Because the array is sized [m + 1][n + 1], i and j represent prefix lengths (1-indexed),
         * not string indices (0-indexed):
         * - dp[0][j] and dp[i][0]: Base cases where one prefix is empty (length 0), so the
         * common subsequence length is 0.
         * - dp[i][j]: Compares text1.substring(0, i) and text2.substring(0, j).
         * - text1.charAt(i - 1) and text2.charAt(j - 1): The last characters of those two prefixes.
         * - dp[m][n]: The final answer covering the full lengths of both strings (m and n).
         * <p>
         * How the transitions work:
         * - Characters match (text1.charAt(i - 1) == text2.charAt(j - 1)): Both characters extend
         * the best common subsequence found before them (dp[i - 1][j - 1] + 1).
         * - Characters don't match: You take the longer result from dropping the last character
         * of either text1 (dp[i - 1][j]) or text2 (dp[i][j - 1]).
         */


        public int longestCommonSubsequence(String text1, String text2) {
            int m = text1.length();
            int n = text2.length();
            int[][] dp = new int[m + 1][n + 1];
            for (int i = 1; i <= m; i++) {
                for (int j = 1; j <= n; j++) {
                    if (text1.charAt(i - 1) == text2.charAt(j - 1)) {
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    } else {
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }
            return dp[m][n];
        }
    }

    public static class Solution3 {
        /**
         * This is my organic version after internalizing the classic DP thought using m and n size instead of m + 1 and n + 1 size.
         * Not saying this is better, but just one version from myself, it could be refactored to use m and n size to save the two extra for loops for the base initialization.
         */
        public int longestCommonSubsequence(String text1, String text2) {
            int m = text1.length();
            int n = text2.length();
            int[][] dp = new int[m][n];
            for (int i = 0; i < m; i++) {
                if (text1.charAt(i) == text2.charAt(0)) {
                    dp[i][0] = 1;
                } else if (i > 0) {
                    dp[i][0] = dp[i - 1][0];
                }
            }
            for (int j = 0; j < n; j++) {
                if (text1.charAt(0) == text2.charAt(j)) {
                    dp[0][j] = 1;
                } else if (j > 0) {
                    dp[0][j] = dp[0][j - 1];
                }
            }
            for (int i = 1; i < m; i++) {
                for (int j = 1; j < n; j++) {
                    if (text1.charAt(i) == text2.charAt(j)) {
                        dp[i][j] = dp[i - 1][j - 1] + 1;
                    } else {
                        dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                    }
                }
            }
            return dp[m - 1][n - 1];
        }
    }
}
