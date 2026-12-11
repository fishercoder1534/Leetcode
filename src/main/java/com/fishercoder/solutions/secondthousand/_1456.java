package com.fishercoder.solutions.secondthousand;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class _1456 {
    public static class Solution1 {
        Set<Character> vowels = new HashSet<>(Arrays.asList('a', 'e', 'i', 'o', 'u'));

        public int maxVowels(String s, int k) {
            int maxVowelCount = 0;
            int i = 0;
            for (; i < k; i++) {
                if (vowels.contains(s.charAt(i))) {
                    maxVowelCount++;
                }
            }
            int currentVowelCount = maxVowelCount;
            for (; i < s.length(); i++) {
                if (vowels.contains(s.charAt(i))) {
                    currentVowelCount++;
                }
                if (vowels.contains(s.charAt(i - k))) {
                    currentVowelCount--;
                }
                maxVowelCount = Math.max(maxVowelCount, currentVowelCount);
            }
            return maxVowelCount;
        }
    }
}
