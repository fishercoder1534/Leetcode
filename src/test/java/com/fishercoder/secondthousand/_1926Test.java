package com.fishercoder.secondthousand;

import com.fishercoder.common.utils.CommonUtils;
import com.fishercoder.solutions.secondthousand._1926;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class _1926Test {
    private _1926.Solution1 solution1;

    @BeforeEach
    public void setup() {
        solution1 = new _1926.Solution1();
    }

    @Test
    public void test1() {
        assertEquals(1, solution1.nearestExit(CommonUtils.convertLeetCodeRegular2DCharArrayInputIntoJavaArray("[\"+\",\"+\",\".\",\"+\"],[\".\",\".\",\".\",\"+\"],[\"+\",\"+\",\"+\",\".\"]"), new int[]{1, 2}));
    }

    @Test
    public void test2() {
        assertEquals(2, solution1.nearestExit(CommonUtils.convertLeetCodeRegular2DCharArrayInputIntoJavaArray("[\"+\",\"+\",\"+\"],[\".\",\".\",\".\"],[\"+\",\"+\",\"+\"]"), new int[]{1, 0}));
    }

    @Test
    public void test3() {
        assertEquals(-1, solution1.nearestExit(CommonUtils.convertLeetCodeRegular2DCharArrayInputIntoJavaArray("[\".\",\"+\"]"), new int[]{0, 0}));
    }
}
