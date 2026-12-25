package com.fishercoder.secondthousand;

import com.fishercoder.solutions.secondthousand._1006;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class _1006Test {
    private _1006.Solution1 solution1;

    @BeforeEach
    public void setup() {
        solution1 = new _1006.Solution1();
    }

    @Test
    public void test1() {
        assertEquals(7, solution1.clumsy(4));
    }

    @Test
    public void test2() {
        assertEquals(12, solution1.clumsy(10));
    }

    @Test
    public void test3() {
        assertEquals(1, solution1.clumsy(1));
    }

}
