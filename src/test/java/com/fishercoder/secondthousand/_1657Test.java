package com.fishercoder.secondthousand;

import com.fishercoder.solutions.secondthousand._1657;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class _1657Test {
    private _1657.Solution1 solution1;
    private _1657.Solution2 solution2;

    @BeforeEach
    public void setup() {
        solution1 = new _1657.Solution1();
        solution2 = new _1657.Solution2();
    }

    @Test
    public void test1() {
        assertTrue(solution1.closeStrings("abc", "bca"));
    }

    @Test
    public void test2() {
        assertFalse(solution1.closeStrings("a", "aa"));
    }

    @Test
    public void test3() {
        assertTrue(solution1.closeStrings("cabbba", "abbccc"));
    }

    @Test
    public void test4() {
        assertFalse(solution1.closeStrings("cabbba", "aabbss"));
    }

    @Test
    public void test5() {
        assertFalse(solution1.closeStrings("abbbzcf", "babzzcz"));
    }

    @Test
    public void test6() {
        assertTrue(solution2.closeStrings("cabbba", "abbccc"));
    }

    @Test
    public void test7() {
        assertFalse(solution2.closeStrings("abbbzcf", "babzzcz"));
    }

    @Test
    public void test8() {
        assertFalse(solution2.closeStrings("cabbba", "aabbss"));
    }

    @Test
    public void test9() {
        assertFalse(solution2.closeStrings("a", "aa"));
    }

    @Test
    public void test10() {
        assertTrue(solution2.closeStrings("ba", "ab"));
    }
}
