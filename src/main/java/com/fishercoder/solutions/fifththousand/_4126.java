package com.fishercoder.solutions.fifththousand;

public class _4126 {
    public static class Solution1 {
        int mod = 1000000007;

        public int countValidStrings(int n, int k) {
            long ans = 1;
            for (int i = 0; i < n; i++) {
                if (i - k >= 0) {
                    ans *= 25;
                } else {
                    ans *= 26;
                }
                ans %= mod;
            }
            return (int) ans;
        }
    }
}
