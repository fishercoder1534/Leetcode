package com.fishercoder.secondthousand;

import static org.junit.jupiter.api.Assertions.assertEquals;

import com.fishercoder.common.classes.TreeNode;
import com.fishercoder.common.utils.TreeUtils;
import com.fishercoder.solutions.secondthousand._1372;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class _1372Test {
    private _1372.Solution1 solution1;
    private _1372.Solution2 solution2;
    private static TreeNode root;

    @Test
    public void test1() {
        solution1 = new _1372.Solution1();
        root = TreeUtils.constructBinaryTree(Arrays.asList(1, null, 1, 1, 1, null, null, 1, 1, null, 1, null, null, null, 1, null, 1));
        TreeUtils.printBinaryTree(root);
        assertEquals(3, solution1.longestZigZag(root));
    }

    @Test
    public void test2() {
        solution1 = new _1372.Solution1();
        root = TreeUtils.constructBinaryTree(Arrays.asList(1, 2, 3, null, 4, null, null, 5, 6, null, 7));
        TreeUtils.printBinaryTree(root);
        assertEquals(4, solution1.longestZigZag(root));
    }

    @Test
    public void test3() {
        solution1 = new _1372.Solution1();
        root = TreeUtils.constructBinaryTree(Arrays.asList(1));
        TreeUtils.printBinaryTree(root);
        assertEquals(0, solution1.longestZigZag(root));
    }

    @Test
    public void test4() {
        solution2 = new _1372.Solution2();
        root = TreeUtils.constructBinaryTree(Arrays.asList(1, null, 1, 1, 1, null, null, 1, 1, null, 1, null, null, null, 1, null, 1));
        TreeUtils.printBinaryTree(root);
        assertEquals(3, solution2.longestZigZag(root));
    }

    @Test
    public void test5() {
        solution2 = new _1372.Solution2();
        root = TreeUtils.constructBinaryTree(Arrays.asList(1, 2, 3, null, 4, null, null, 5, 6, null, 7));
        TreeUtils.printBinaryTree(root);
        assertEquals(4, solution2.longestZigZag(root));
    }
}
