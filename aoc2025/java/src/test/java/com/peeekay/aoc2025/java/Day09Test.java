package com.peeekay.aoc2025.java;

import com.peeekay.aocCommon.AOCPuzzle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day09Test {
    final AOCPuzzle day = new Day09(true);

    @Test
    void part1() {
        Assertions.assertEquals(50L, day.part1());
    }

    @Test
    void part2() {
        Assertions.assertEquals(24L, day.part2());
    }
}