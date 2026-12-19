package com.fishercoder.solutions.fifththousand;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class _4145 {
    public static class Solution1 {
        public int countSubarrays(int[] nums) {
            int count = 0;
            Map<Integer, List<Integer>> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                List<Integer> indexes = map.getOrDefault(nums[i], new ArrayList<>());
                indexes.add(i);
                map.put(nums[i], indexes);
            }
            for (int key : map.keySet()) {
                List<Integer> indexes = map.getOrDefault(key, new ArrayList<>());
                count += indexes.size() - 1;
            }
            return count;
        }
    }
}
