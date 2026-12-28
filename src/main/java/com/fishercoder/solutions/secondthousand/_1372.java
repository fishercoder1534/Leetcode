package com.fishercoder.solutions.secondthousand;

import com.fishercoder.common.classes.TreeNode;

import java.util.LinkedList;
import java.util.Queue;

public class _1372 {
    public static class Solution1 {
        /**
         * credit: https://leetcode.com/problems/longest-zigzag-path-in-a-binary-tree/discuss/531808/Java-Recursion-Try-each-node-as-a-zigzag-root-then-return-valid-sum-to-parent
         */
        int maxLength = 0;

        public int longestZigZag(TreeNode root) {
            dfs(root, true);
            return maxLength;
        }

        private int dfs(TreeNode root, boolean isLeft) {
            if (root == null) {
                return 0;
            }
            int left = dfs(root.left, false);
            int right = dfs(root.right, true);
            maxLength = Math.max(maxLength, left);
            maxLength = Math.max(maxLength, right);
            return 1 + (isLeft ? left : right);
        }
    }

    public static class Solution2 {
        /**
         * Credit: Gemini
         */
        int longest = 0;

        public int longestZigZag(TreeNode root) {
            if (root == null) {
                return 0;
            }
            dfs(root.left, true, 1);
            dfs(root.right, false, 1);
            return longest;
        }

        private void dfs(TreeNode root, boolean isLeft, int steps) {
            if (root == null) {
                return;
            }
            longest = Math.max(longest, steps);
            if (isLeft) {
                dfs(root.right, false, steps + 1);
                dfs(root.left, true, 1); // reset it
            } else {
                dfs(root.left, true, steps + 1);
                dfs(root.right, false, 1); // reset it
            }
        }
    }

    public static class Solution3 {
        /**
         * My naive solution, BFS * DFS, this is O(N^2) and get TLE and not AC'd on LeetCode.
         */
        int longestZig = 0;

        public int longestZigZag(TreeNode root) {
            if (root == null) {
                return 0;
            }

            Queue<TreeNode> queue = new LinkedList<>();
            queue.add(root);

            while (!queue.isEmpty()) {
                int size = queue.size();
                for (int i = 0; i < size; i++) {
                    TreeNode node = queue.poll();
                    dfs(node, 0);
                    if (node.left != null) {
                        queue.add(node.left);
                    }
                    if (node.right != null) {
                        queue.add(node.right);
                    }
                }
            }
            return longestZig;
        }

        private int dfs(TreeNode node, int length) {
            if (node == null) {
                return 0;
            }
            longestZig = Math.max(longestZig, zigZagDfs(node.left, length, true));
            longestZig = Math.max(longestZig, zigZagDfs(node.right, length, false));
            return longestZig;
        }

        private int zigZagDfs(TreeNode root, int length, boolean goLeft) {
            // Return the accumulated edge count once we fall off the path
            if (root == null) {
                return length;
            }

            if (goLeft) {
                return zigZagDfs(root.right, length + 1, !goLeft);
            } else {
                return zigZagDfs(root.left, length + 1, !goLeft);
            }
        }
    }
}
