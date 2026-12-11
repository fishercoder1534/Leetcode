package com.fishercoder.solutions.firstthousand;

public class _643 {

    public static class Solution1 {
        public double findMaxAverage(int[] nums, int k) {
            double sum = 0;
            int i = 0;
            for (; i < k; i++) {
                sum += nums[i];
            }
            double maxAverage = sum / k;
            for (; i < nums.length; i++) {
                sum -= nums[i - k];
                sum += nums[i];
                maxAverage = Math.max(maxAverage, sum / k);
            }
            return maxAverage;
        }
    }
}
