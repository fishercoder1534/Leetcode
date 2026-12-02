package com.fishercoder.firstthousand;

import com.fishercoder.solutions.firstthousand._790;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class _790Test {
    private _790.Solution1 solution1;

    @BeforeEach
    public void setup() {
        solution1 = new _790.Solution1();
    }

    @Test
    public void test1() {
        assertEquals(5, solution1.numTilings(3));
    }

    @Test
    public void test2() {
        assertEquals(11, solution1.numTilings(4));
    }

    @Test
    public void test3() {
        assertEquals(24, solution1.numTilings(5));
    }
}
