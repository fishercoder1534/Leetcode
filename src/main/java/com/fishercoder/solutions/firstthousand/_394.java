package com.fishercoder.solutions.firstthousand;

import java.util.ArrayDeque;
import java.util.Deque;

public class _394 {

    public static class Solution1 {
        /**
         * My completely original solution on 7/27/2026
         */
        public String decodeString(String s) {
            Deque<String> stack = new ArrayDeque<>();
            /**
             * The idea is:
             * 1. if we encounter ], then we'll have to start popping chars off of the stack and duplicate the string to how many times we are supposed to;
             * 2. if we encounter a digit, we'll find all connected digits and parse them into a number and throw it back onto the stack;
             * 3. for all other s.charAt[i], we just add them onto the stack pop.
             */
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == ']') {
                    StringBuilder sb = new StringBuilder();
                    while (!stack.isEmpty() && !stack.peek().equals("[")) {
                        sb.append(stack.pop());
                    }
                    stack.pop(); // pop '['
                    String str = sb.toString();
                    int times = Integer.parseInt(stack.pop());
                    sb.setLength(0);
                    while (times-- > 0) {
                        sb.append(str);
                    }
                    stack.push(sb.toString());
                } else if (Character.isDigit(s.charAt(i))) {
                    StringBuilder sb = new StringBuilder();
                    while (i < s.length() && Character.isDigit(s.charAt(i))) {
                        sb.append(s.charAt(i++));
                    }
                    i--; // decrement one here because we over-increment by one when the while
                    // condition no longer holds
                    int times = Integer.parseInt(sb.toString());
                    stack.push(String.valueOf(times));
                } else {
                    stack.push(s.charAt(i) + "");
                }
            }
            StringBuilder sb = new StringBuilder();
            while (!stack.isEmpty()) {
                sb.append(stack.pop());
            }
            return sb.reverse().toString();
        }
    }

    public static class Solution2 {
        /**
         * My completely original solution on 12/27/2026 using standard pollLast() operation now, so no confusion whether it's polling from the front or the back of a Deque.
         */
        public String decodeString(String s) {
            Deque<String> stack = new ArrayDeque<>();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < s.length(); i++) {
                char c = s.charAt(i);
                if (c == '[') {
                    stack.addLast(c + "");
                } else if (Character.isDigit(c)) {
                    //keep going since the number might have up to 3 digits
                    sb.setLength(0);
                    while (i < s.length() && Character.isDigit(s.charAt(i))) {
                        sb.append(s.charAt(i++));
                    }
                    i--;
                    stack.addLast(sb.toString());
                } else if (Character.isAlphabetic(c)) {
                    //keep going since the string could have more than one char
                    sb.setLength(0);
                    while (i < s.length() && Character.isAlphabetic(s.charAt(i))) {
                        sb.append(s.charAt(i++));
                    }
                    i--;
                    stack.addLast(sb.toString());
                } else {
                    //it is ']' so we'll start polling from the stack
                    sb.setLength(0);
                    while (!stack.isEmpty() && !stack.peekLast().equals("[")) {
                        sb.insert(0, stack.pollLast());
                    }
                    stack.pollLast();//poll off '['
                    int count = Integer.parseInt(stack.pollLast());
                    StringBuilder sb2 = new StringBuilder();
                    while (count-- > 0) {
                        sb2.append(sb);
                    }
                    stack.addLast(sb2.toString());
                }
            }
            sb.setLength(0);
            while (stack.size() > 0) {
                sb.append(stack.pollFirst());
            }
            return sb.toString();
        }

    }
}
