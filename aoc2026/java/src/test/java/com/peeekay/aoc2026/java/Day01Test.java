package com.peeekay.aoc2026.java;

import com.peeekay.aocCommon.AOCPuzzle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day01Test {
    final AOCPuzzle day = new Day01(true);

    @Test
    void bothPartsExpected() {
        Assertions.assertEquals(186276L, day.part1());
        Assertions.assertEquals(193050L, day.part2());
    }
}
