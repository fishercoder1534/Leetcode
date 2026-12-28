package com.fishercoder.solutions.secondthousand;

public class _1732 {
    public static class Solution1 {
        public int largestAltitude(int[] gain) {
            int max = 0;
            int sum = 0;
            for (int i = 0; i < gain.length; i++) {
                sum += gain[i];
                max = Math.max(max, sum);
            }
            return max;
        }
    }
}
