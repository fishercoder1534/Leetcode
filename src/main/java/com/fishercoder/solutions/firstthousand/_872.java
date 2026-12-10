package com.fishercoder.solutions.firstthousand;

import com.fishercoder.common.classes.TreeNode;

import java.util.ArrayList;
import java.util.List;

public class _872 {
    public static class Solution1 {
        public boolean leafSimilar(TreeNode root1, TreeNode root2) {
            List<Integer> leaves1 = preorder(root1, new ArrayList<>());
            List<Integer> leaves2 = preorder(root2, new ArrayList<>());
            return leaves1.equals(leaves2);
        }

        private List<Integer> preorder(TreeNode root, List<Integer> leaves) {
            if (root == null) {
                return leaves;
            }
            if (root.left == null && root.right == null) {
                leaves.add(root.val);
                return leaves;
            }
            preorder(root.left, leaves);
            preorder(root.right, leaves);
            return leaves;
        }
    }
}
