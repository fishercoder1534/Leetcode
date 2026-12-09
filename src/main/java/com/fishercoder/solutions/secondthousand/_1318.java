package com.fishercoder.solutions.secondthousand;

public class _1318 {
    public static class Solution1 {
        /**
         * My completely original solution, got it AC'd at first submission!
         */
        public int minFlips(int a, int b, int c) {
            String binA = String.format("%32s", Integer.toBinaryString(a)).replace(' ', '0');
            String binB = String.format("%32s", Integer.toBinaryString(b)).replace(' ', '0');
            String binC = String.format("%32s", Integer.toBinaryString(c)).replace(' ', '0');
            int ops = 0;
            for (int i = 0; i < binA.length(); i++) {
                if (binC.charAt(i) == '0') {
                    if (binA.charAt(i) == '1') {
                        ops++;
                    }
                    if (binB.charAt(i) == '1') {
                        ops++;
                    }
                } else {
                    if (binA.charAt(i) == '0' && binB.charAt(i) == '0') {
                        ops++;
                    }
                }
            }
            return ops;
        }
    }
}
