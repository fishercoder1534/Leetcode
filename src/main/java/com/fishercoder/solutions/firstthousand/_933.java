package com.fishercoder.solutions.firstthousand;

import java.util.ArrayDeque;
import java.util.Deque;

public class _933 {
    public static class Solution1 {
        public static class RecentCounter {

            Deque<Integer> slidingWindow;

            public RecentCounter() {
                slidingWindow = new ArrayDeque<>();
            }

            public int ping(int t) {
                slidingWindow.addLast(t);
                int lowerBound = t - 3000;
                while (!slidingWindow.isEmpty() && slidingWindow.peek() < lowerBound) {
                    slidingWindow.pollFirst();
                }
                return slidingWindow.size();
            }
        }
    }
}
