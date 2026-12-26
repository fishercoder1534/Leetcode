package com.fishercoder.solutions.fourththousand;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class _3679 {
    public static class Solution1 {
        /**
         * My completely original solution, AC'd in 21 mins, practice does make perfect!
         */
        public int minArrivalsToDiscard(int[] arrivals, int w, int m) {
            Deque<int[]> queue = new ArrayDeque<>();
            Map<Integer, Integer> map = new HashMap<>();
            int discarded = 0;
            for (int i = 0; i < arrivals.length; i++) {
                int left = Math.max(1, i + 1 - w + 1); // it's 1-indexed

                while (!queue.isEmpty() && queue.peekFirst()[0] < left) {
                    int[] first = queue.pollFirst();
                    map.put(first[1], map.get(first[1]) - 1);
                }


                if (map.getOrDefault(arrivals[i], 0) < m) {
                    map.put(arrivals[i], map.getOrDefault(arrivals[i], 0) + 1);
                    queue.addLast(new int[]{i + 1, arrivals[i]});// it's 1-indexed
                } else {
                    discarded++;
                }
            }
            return discarded;
        }
    }
}
