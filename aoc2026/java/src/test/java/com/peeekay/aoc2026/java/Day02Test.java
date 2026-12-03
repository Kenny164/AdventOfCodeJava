package com.peeekay.aoc2026.java;

import com.peeekay.aocCommon.AOCPuzzle;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Day02Test {
    final AOCPuzzle day = new Day02(true);

        @Test
        void bothPartsExpected() {
            Assertions.assertEquals(16L, day.part1());
            Assertions.assertEquals(0L, day.part2());
        }
}
