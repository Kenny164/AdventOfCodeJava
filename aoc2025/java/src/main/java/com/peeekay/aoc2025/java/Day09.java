package com.peeekay.aoc2025.java;

import com.peeekay.aocCommon.AOCPuzzle;

import java.util.ArrayList;
import java.util.List;

public class Day09 extends AOCPuzzle {
    List<int[][]> rects = new ArrayList<>();

    public Day09(boolean isTest) {
        super(2025, 9, isTest);

        List<String> inp = resourceAsList();
        for (int i = 0; i < inp.size() - 1; i++) {
            for (int j = i + 1; j < inp.size(); j++) {
                var a = inp.get(i).split(",");
                var b = inp.get(j).split(",");
                rects.add(new int[][]{new int[] {Integer.parseInt(a[0]), Integer.parseInt(a[1])}, 
                        new int[] {Integer.parseInt(b[0]), Integer.parseInt(b[1])}});
            }
        }        
    }

    @Override
    public Object part1() {
        return rects.stream().mapToLong(r -> {
            var a = Math.min(r[0][0], r[0][1]);
            var b = Math.max(r[1][0], r[1][1]);
            return (long) a * b;
        }).max().getAsLong();
    }

    @Override
    public Object part2() {
        return 0;
    }
}
