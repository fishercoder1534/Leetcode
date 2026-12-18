package com.fishercoder.solutions.firstthousand;

import com.fishercoder.common.classes.TreeNode;

import java.util.HashMap;
import java.util.Map;

public class _437 {

    public static class Solution1 {
        /**
         * Time: O(n^2)
         * Space: O(n)
         */
        public int pathSum(TreeNode root, int targetSum) {
            if (root == null) {
                return 0;
            }
            return preorderDfs(root, 0L, targetSum) + pathSum(root.left, targetSum) + pathSum(root.right, targetSum);
        }

        private int preorderDfs(TreeNode root, long sumSoFar, int targetSum) {
            if (root == null) {
                return 0;
            }
            sumSoFar += root.val;
            int count = 0;
            if (sumSoFar == targetSum) {
                count++;
            }
            count += preorderDfs(root.left, sumSoFar, targetSum);
            count += preorderDfs(root.right, sumSoFar, targetSum);
            return count;
        }
    }

    public static class Solution2 {
        /**
         * Time: O(n)
         * Space: O(n)
         * Credit: Gemini
         * Step through test2 will help visualize this DFS by a lot!
         */
        public int pathSum(TreeNode root, int targetSum) {
            Map<Long, Integer> prefixSumCountMap = new HashMap<>();
            //base case: a prefix sum of 0 is always seen once: for paths starting at the root
            //This map stores (prefixSum -> frequency) seen along the current root-to-node path.
            prefixSumCountMap.put(0L, 1);
            return preorderDfs(root, 0L, targetSum, prefixSumCountMap);
        }

        private int preorderDfs(TreeNode root, long currentSum, int targetSum, Map<Long, Integer> prefixSumMap) {
            if (root == null) {
                return 0;
            }
            currentSum += root.val;

            //check if there's a prefix path that we can subtract to reach targetSum
            int validPaths = prefixSumMap.getOrDefault(currentSum - targetSum, 0);

            //add the current prefix sum to the map to make it available for child nodes
            prefixSumMap.put(currentSum, prefixSumMap.getOrDefault(currentSum, 0) + 1);

            //recurse into left and right subtrees and accumulate total valid paths
            validPaths += preorderDfs(root.left, currentSum, targetSum, prefixSumMap);
            validPaths += preorderDfs(root.right, currentSum, targetSum, prefixSumMap);

            //backtrack, removing the current node's contribution before returning ensures sibling branches don't see invalid prefix sums.
            prefixSumMap.put(currentSum, prefixSumMap.get(currentSum) - 1);
            return validPaths;
        }
    }
}
