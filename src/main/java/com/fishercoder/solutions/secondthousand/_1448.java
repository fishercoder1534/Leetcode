package com.fishercoder.solutions.secondthousand;

import com.fishercoder.common.classes.TreeNode;

public class _1448 {
    public static class Solution1 {

        public int goodNodes(TreeNode root) {
            return dfs(root, root.val);
        }

        private int dfs(TreeNode root, int maxSofar) {
            if (root == null) {
                return 0;
            }

            int count = 0;
            if (root.val >= maxSofar) {
                count++;
                maxSofar = root.val;
            }
            count += dfs(root.left, maxSofar);
            count += dfs(root.right, maxSofar);
            return count;
        }
    }

    public static class Solution2 {
        /**
         * My completely original solution.
         */
        int goodNodes = 0;

        public int goodNodes(TreeNode root) {
            if (root == null) {
                return 0;
            }
            preorder(root, root.val);
            return goodNodes;
        }

        private void preorder(TreeNode root, int maxValue) {
            if (root == null) {
                return;
            }
            if (root.val >= maxValue) {
                goodNodes++;
            }
            preorder(root.left, Math.max(maxValue, root.val));
            preorder(root.right, Math.max(maxValue, root.val));
        }
    }
}
