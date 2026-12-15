package com.fishercoder.solutions.firstthousand;

import java.util.ArrayDeque;
import java.util.Deque;

public class _649 {

    public static class Solution1 {
        public String predictPartyVictory(String senate) {
            Deque<Integer> radiantQ = new ArrayDeque<>();
            Deque<Integer> direQ = new ArrayDeque<>();
            int len = senate.length();
            for (int i = 0; i < len; i++) {
                if (senate.charAt(i) == 'R') {
                    radiantQ.addLast(i);
                } else {
                    direQ.addLast(i);
                }
            }

            // Simulate rounds until one queue becomes empty
            while (!radiantQ.isEmpty() && !direQ.isEmpty()) {
                int radiantIndex = radiantQ.pollFirst();
                int direIndex = direQ.pollFirst();

                // The senator with the lower index votes first and bans the other
                if (radiantIndex < direIndex) {
                    // Radiant votes first -> ban Dire -> Radiant moves to next round
                    radiantQ.addLast(radiantIndex + len);
                } else {
                    // Dire votes first -> ban Radiant -> Dire moves to next round
                    direQ.addLast(direIndex + len);
                }
            }
            return radiantQ.isEmpty() ? "Dire" : "Radiant";
        }
    }
}
