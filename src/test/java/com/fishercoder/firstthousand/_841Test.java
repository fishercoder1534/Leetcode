package com.fishercoder.firstthousand;

import com.fishercoder.common.utils.CommonUtils;
import com.fishercoder.solutions.firstthousand._841;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class _841Test {
    private _841.Solution1 solution1;
    private _841.Solution2 solution2;
    private _841.Solution3 solution3;
    private _841.Solution4 solution4;
    private _841.Solution5 solution5;
    private static List<List<Integer>> rooms;

    @BeforeEach
    public void setup() {
        solution1 = new _841.Solution1();
        solution2 = new _841.Solution2();
        solution3 = new _841.Solution3();
        solution4 = new _841.Solution4();
        solution5 = new _841.Solution5();
    }

    @Test
    public void test1() {
        rooms = CommonUtils.convertLeetCodeIrregularLengths2DArrayInputIntoJavaList("[[1],[2],[3],[]]");
        assertTrue(solution1.canVisitAllRooms(rooms));
        assertTrue(solution2.canVisitAllRooms(rooms));
        assertTrue(solution3.canVisitAllRooms(rooms));
        assertTrue(solution4.canVisitAllRooms(rooms));
        assertTrue(solution5.canVisitAllRooms(rooms));
    }

    @Test
    public void test2() {
        rooms = CommonUtils.convertLeetCodeIrregularLengths2DArrayInputIntoJavaList("[[1,3],[3,0,1],[2],[0]]");
        assertFalse(solution1.canVisitAllRooms(rooms));
        assertFalse(solution2.canVisitAllRooms(rooms));
        assertFalse(solution3.canVisitAllRooms(rooms));
    }
}
