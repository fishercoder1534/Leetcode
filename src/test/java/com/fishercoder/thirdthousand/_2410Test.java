package com.fishercoder.thirdthousand;

import com.fishercoder.solutions.thirdthousand._2410;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class _2410Test {
    private _2410.Solution1 solution1;

    @BeforeEach
    public void setup() {
        solution1 = new _2410.Solution1();
    }

    @Test
    public void test1() {
        assertEquals(2, solution1.matchPlayersAndTrainers(new int[]{4, 7, 9}, new int[]{8, 2, 5, 8}));
    }

    @Test
    public void test2() {
        assertEquals(1, solution1.matchPlayersAndTrainers(new int[]{1, 1, 1}, new int[]{10}));
    }
}