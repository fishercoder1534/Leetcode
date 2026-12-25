package com.fishercoder.solutions.secondthousand;

import java.util.ArrayDeque;
import java.util.Deque;

public class _1006 {
    public static class Solution1 {
        /**
         * My completely original solution.
         */
        class IntegerOrOp {
            public IntegerOrOp(char op) {
                this.op = op;
            }

            public IntegerOrOp(int num) {
                this.num = num;
            }

            int num;
            char op;
        }

        char[] operators = new char[]{'*', '/', '+', '-'};

        public int clumsy(int n) {
            if (n <= 1) {
                return n;
            }
            Deque<IntegerOrOp> stack = new ArrayDeque<>();
            int ops = 0;
            while (n > 0) {
                char operator = operators[ops++ % 4];
                int curr = n--;
                if (operator == '*' || operator == '/') {
                    if (stack.isEmpty()) {
                        int next = n--;
                        stack.addLast(new IntegerOrOp(doMultiOrDivision(curr, next, operator)));
                    } else {
                        int prev = stack.pollLast().num; // must/should be an integer here
                        stack.addLast(new IntegerOrOp(doMultiOrDivision(prev, curr, operator)));
                    }
                } else {
                    //it's either + or -
                    stack.addLast(new IntegerOrOp(operator));
                    stack.addLast(new IntegerOrOp(curr));
                }
            }
            //then we poll the stack from the beginning instead of the end
            while (!stack.isEmpty()) {
                int num1 = stack.pollFirst().num;
                if (stack.isEmpty()) {
                    return num1;
                }
                char operator = stack.pollFirst().op;
                int num2 = stack.pollFirst().num;
                stack.addFirst(doAddOrSub(num1, num2, operator));
            }
            return -1;
        }

        private IntegerOrOp doAddOrSub(int num1, int num2, char operator) {
            if (operator == '+') {
                return new IntegerOrOp(num1 + num2);
            } else {
                return new IntegerOrOp(num1 - num2);
            }
        }

        private int doMultiOrDivision(int num1, int num2, char operator) {
            if (operator == '*') {
                return num1 * num2;
            } else {
                return num1 / num2;
            }
        }
    }
}
