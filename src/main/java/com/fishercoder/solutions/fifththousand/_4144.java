package com.fishercoder.solutions.fifththousand;

public class _4144 {
    public static class Solution1 {
        public double extremumRatioSum(int[] nums) {
            double result = 0;
            for (int i = 0; i < nums.length; i++) {
                int mx = nums[i];
                int mn = nums[i];
                for (int j = i; j < nums.length; j++) {
                    mx = Math.max(nums[j], mx);
                    mn = Math.min(nums[j], mn);
                    result += (double) mx / mn;
                }
            }
            return result;
        }
    }
}
