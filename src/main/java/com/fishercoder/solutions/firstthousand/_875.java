package com.fishercoder.solutions.firstthousand;

public class _875 {
    public static class Solution1 {
        public int minEatingSpeed(int[] piles, int h) {
            int min = 1;
            int max = Integer.MIN_VALUE;
            for (int pile : piles) {
                max = Math.max(max, pile);
            }
            int candidate = max;
            do {
                int mid = min + (max - min) / 2;
                long hoursRemaining = canFinishAtSpeed(mid, piles, h);
                if (hoursRemaining >= 0) {
                    candidate = Math.min(candidate, mid);
                    max = mid - 1;
                } else {
                    min = mid + 1;
                }
            } while (min <= max);
            return candidate;
        }

        private long canFinishAtSpeed(long speed, int[] piles, int h) {
            long hours = 0;
            for (int pile : piles) {
                //hours += (pile + speed - 1) / speed; // this is safe to do round up division, e.g. 10 / 3 = 3 as regular division, but if you want to round up, you can do (10 + 3 - 1) / 3 = 12 / 3 = 4, so it gets rounded up
                hours += Math.ceilDiv(pile, speed); //or use this way with Java 18+ to do round-up division
            }
            return h - hours;
        }
    }
}
