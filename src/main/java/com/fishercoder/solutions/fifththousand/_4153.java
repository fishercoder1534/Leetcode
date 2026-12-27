package com.fishercoder.solutions.fifththousand;

public class _4153 {
    public static class Solution1 {
        public int maxLevel(int x, int fastRate, int slowRate, int t) {
            int minsConsumed = 0;
            while (minsConsumed < t) {
                if (x < 70) {
                    minsConsumed += fastRate;
                    if (minsConsumed <= t) {
                        x++;
                    }
                } else {
                    minsConsumed += slowRate;
                    if (minsConsumed <= t) {
                        x++;
                    }
                }
            }
            return Math.min(x, 100);
        }
    }
}
