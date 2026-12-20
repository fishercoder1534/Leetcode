package com.fishercoder.solutions.fifththousand;

public class _4148 {
    public static class Solution1 {
        public int calculateScore(String word, String chars, int[] limits) {
            int score = 0;
            int[] counts = new int[26];
            for (int i = 0; i < limits.length; i++) {
                counts[chars.charAt(i) - 'a'] = limits[i];
            }
            for (char c : word.toCharArray()) {
                if (counts[c - 'a']-- > 0) {
                    score++;
                }
            }
            return score;
        }
    }
}
