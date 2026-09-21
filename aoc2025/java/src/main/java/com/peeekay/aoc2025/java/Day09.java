package com.peeekay.aoc2025.java;

import com.peeekay.aocCommon.AOCPuzzle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static java.lang.Math.max;
import static java.lang.Math.min;

public class Day09 extends AOCPuzzle {
    List<Rect> rects = new ArrayList<>();

    public Day09(boolean isTest) {
        super(2025, 9, isTest);
        List<String> inp = resourceAsList();
        for (int i = 0; i < inp.size() - 1; i++) {
            for (int j = i + 1; j < inp.size(); j++) {
                rects.add(Rect.from(inp.get(i), inp.get(j)));
            }
        }
    }

    @Override
    public Object part1() {
        return rects.stream().mapToLong(Rect::area).max().orElse(0);
    }

    @Override
    public Object part2() {
        return 0;
    }

    record Rect(int minX, int maxX, int minY, int maxY) {
        static Rect from(String a, String b){
            int[] as = Arrays.stream(a.split(",")).mapToInt(Integer::parseInt).toArray();
            int[] bs = Arrays.stream(b.split(",")).mapToInt(Integer::parseInt).toArray();
            return new Rect(Math.min(as[0], bs[0]), Math.max(as[0], bs[0]), Math.min(as[1], bs[1]), Math.max(as[1], bs[1]));
        }

        long area() {
            return (maxX - minX + 1L) * (maxY - minY + 1L);
        }
    }
}
