package com.fishercoder.fourththousand;

import com.fishercoder.solutions.fourththousand._3679;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class _3679Test {
    private _3679.Solution1 solution1;

    @BeforeEach
    public void setup() {
        solution1 = new _3679.Solution1();
    }

    @Test
    public void test1() {
        assertEquals(0, solution1.minArrivalsToDiscard(new int[]{1, 2, 1, 3, 1}, 4, 2));
    }

    @Test
    public void test2() {
        assertEquals(1, solution1.minArrivalsToDiscard(new int[]{1, 2, 3, 3, 3, 4}, 3, 2));
    }

}
