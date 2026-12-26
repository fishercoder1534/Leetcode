package com.fishercoder.solutions.secondthousand;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class _1207 {
    public static class Solution1 {
        public boolean uniqueOccurrences(int[] arr) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < arr.length; i++) {
                map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            }
            Set<Integer> set = new HashSet<>();
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (!set.add(entry.getValue())) {
                    return false;
                }
            }
            return true;
        }
    }
}
