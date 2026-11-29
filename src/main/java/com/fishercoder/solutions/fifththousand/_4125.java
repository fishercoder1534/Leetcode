package com.fishercoder.solutions.fifththousand;

import java.util.HashSet;
import java.util.Set;

public class _4125 {
    public static class Solution1 {

        public int findMirrorException(int[] nums) {
            Set<Integer> set = new HashSet<>();
            for (int num : nums) {
                set.add(num);
            }
            for (int num : nums) {
                int mirror = getMirror(num);
                if (!set.contains(mirror)) {
                    return num;
                }
            }
            return -1;
        }

        private int getMirror(int num) {
            StringBuilder sb = new StringBuilder();
            while (num != 0) {
                sb.append(num % 10);
                num /= 10;
            }
            return Integer.parseInt(sb.toString());
        }
    }
}
