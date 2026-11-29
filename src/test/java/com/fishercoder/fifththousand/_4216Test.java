package com.fishercoder.fifththousand;

import com.fishercoder.solutions.fifththousand._4126;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class _4216Test {
    private _4126.Solution1 solution1;

    @BeforeEach
    public void setup() {
        solution1 = new _4126.Solution1();
    }

    @Test
    public void test1() {
        assertEquals(16250, solution1.countValidStrings(3, 1));
    }

    @Test
    public void test2() {
        assertEquals(16900, solution1.countValidStrings(3, 2));
    }

    @Test
    public void test3() {
        assertEquals(140249951, solution1.countValidStrings(7, 4));
    }

}
