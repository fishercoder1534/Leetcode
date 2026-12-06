package com.fishercoder.fifththousand;

import com.fishercoder.solutions.fifththousand._4131;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class _4131Test {
    private _4131.Solution1 solution1;

    @BeforeEach
    public void setup() {
        solution1 = new _4131.Solution1();
    }

    @Test
    public void test1() {
        assertEquals("zab", solution1.decryptMessage("abc#1"));
    }
}
