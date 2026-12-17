package com.fishercoder.solutions.firstthousand;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;

public class _735 {
    public static class Solution1 {
        /**
         * My completely original solution using a queue.
         */
        public int[] asteroidCollision(int[] asteroids) {
            Deque<Integer> queue = new ArrayDeque<>();
            for (int i = 0; i < asteroids.length; i++) {
                if (queue.isEmpty()) {
                    queue.addLast(asteroids[i]);
                } else {
                    if (queue.peekLast() > 0) {
                        if (asteroids[i] < 0) {
                            //the negative one will collide all smaller positive ones
                            while (!queue.isEmpty() && queue.peekLast() >= 0 && Math.abs(asteroids[i]) > queue.peekLast()) {
                                queue.pollLast();
                            }
                            if (queue.isEmpty() || queue.peekLast() < 0) {
                                queue.addLast(asteroids[i]);
                            } else if (queue.peekLast() == Math.abs(asteroids[i]) && queue.peekLast() > 0) {
                                queue.pollLast();
                            }
                        } else {
                            queue.addLast(asteroids[i]);
                        }
                    } else {
                        queue.addLast(asteroids[i]);
                    }
                }
            }
            int[] result = new int[queue.size()];
            for (int i = 0; i < result.length; i++) {
                result[i] = queue.pollFirst();
            }
            return result;
        }
    }

    public static class Solution2 {
        /*
         * My completely original solution on 11/5/2021.
         */
        public int[] asteroidCollision(int[] asteroids) {
            Deque<Integer> stack = new LinkedList<>();
            for (int a : asteroids) {
                if (a > 0) {
                    stack.addLast(a);
                } else {
                    if (!stack.isEmpty() && stack.peekLast() > 0) {
                        if (stack.peekLast() > Math.abs(a)) {
                            continue;
                        } else if (stack.peekLast() == Math.abs(a)) {
                            stack.pollLast();
                        } else {
                            while (!stack.isEmpty()
                                    && stack.peekLast() > 0
                                    && stack.peekLast() < Math.abs(a)) {
                                stack.pollLast();
                            }
                            if (!stack.isEmpty()
                                    && stack.peekLast() > 0
                                    && stack.peekLast() == Math.abs(a)) {
                                stack.pollLast();
                            } else if (stack.isEmpty() || stack.peekLast() < 0) {
                                stack.addLast(a);
                            }
                        }
                    } else {
                        stack.addLast(a);
                    }
                }
            }
            int[] ans = new int[stack.size()];
            for (int i = stack.size() - 1; i >= 0; i--) {
                ans[i] = stack.pollLast();
            }
            return ans;
        }
    }

    public static class Solution3 {
        /*
         * My completely original solution on 1/14/2022.
         */
        public int[] asteroidCollision(int[] asteroids) {
            Deque<Integer> stack = new LinkedList<>();
            for (int i = 0; i < asteroids.length; i++) {
                int a = asteroids[i];
                if (a > 0) {
                    stack.addLast(a);
                } else {
                    if (!stack.isEmpty() && stack.peekLast() > 0) {
                        if (stack.peekLast() > Math.abs(a)) {
                            continue;
                        } else if (stack.peekLast() == Math.abs(a)) {
                            stack.pollLast();
                        } else {
                            stack.pollLast();
                            i--;
                        }
                    } else {
                        stack.addLast(a);
                    }
                }
            }
            int[] ans = new int[stack.size()];
            for (int i = ans.length - 1; i >= 0; i--) {
                ans[i] = stack.pollLast();
            }
            return ans;
        }
    }

    public static class Solution4 {
        /*
         * My completely original solution on 7/19/2024.
         */
        public int[] asteroidCollision(int[] asteroids) {
            Deque<Integer> stack = new LinkedList<>();
            for (int asteroid : asteroids) {
                if (asteroid < 0 && !stack.isEmpty() && stack.peekLast() > 0) {
                    boolean bothRemoved = false;
                    while (!stack.isEmpty()
                            && stack.peekLast() > 0
                            && stack.peekLast() <= -asteroid) {
                        if (stack.peekLast() == -asteroid) {
                            bothRemoved = true;
                            stack.pollLast();
                            break;
                        } else if (stack.peekLast() < -asteroid) {
                            stack.pollLast();
                        }
                    }
                    if ((stack.isEmpty() || stack.peekLast() < 0) && !bothRemoved) {
                        stack.addLast(asteroid);
                    }
                } else {
                    stack.addLast(asteroid);
                }
            }
            int[] result = new int[stack.size()];
            int i = 0;
            while (!stack.isEmpty()) {
                result[i++] = stack.pollFirst();
            }
            return result;
        }
    }

    public static class Solution5 {
        /**
         * A more concise one.
         */
        public int[] asteroidCollision(int[] asteroids) {
            Deque<Integer> stack = new ArrayDeque<>();
            for (int i = 0; i < asteroids.length; i++) {
                boolean shouldAddToStack = true;
                while (!stack.isEmpty() && (stack.peek() > 0 && asteroids[i] < 0)) {
                    if (Math.abs(stack.peek()) < Math.abs(asteroids[i])) {
                        stack.pop();
                    } else if (Math.abs(stack.peek()) > Math.abs(asteroids[i])) {
                        shouldAddToStack = false;
                        break;
                    } else {
                        stack.pop();
                        shouldAddToStack = false;
                        break;
                    }
                }
                if (shouldAddToStack) {
                    stack.push(asteroids[i]);
                }
            }
            int[] result = new int[stack.size()];
            for (int i = 0; i < result.length; i++) {
                result[i] = stack.pollLast();
            }
            return result;
        }
    }
}
