package com.fishercoder.solutions.fifththousand;

public class _4149 {
    public static class Solution1 {
        public long extremumRatioSum(int[] nums) {
            long result = 0L;
            long streak = 0L;
            int len = nums.length;
            for (int i = 0; i < len; i++) {
                if (i > 0 && nums[i] == nums[i - 1]) {
                    streak++;
                } else {
                    streak = 1L;
                }
                result += streak;
            }
            return result;
        }
    }
}
