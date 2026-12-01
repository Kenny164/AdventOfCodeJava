package com.peeekay.aoc2025.java;

import com.peeekay.aocCommon.AOCPuzzle;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Day09 extends AOCPuzzle {
    List<Rect> rects = new ArrayList<>();
    Rect[] peri;
    long p1, p2;

    public Day09(boolean isTest) {
        super(2025, 9, isTest);
        List<String> inp = resourceAsList();
        peri = new Rect[inp.size()];

        for (int i = 0; i < inp.size() - 1; i++) {
            for (int j = i + 1; j < inp.size(); j++) {
                rects.add(Rect.from(inp.get(i), inp.get(j)));
            }
        }

        for (int i = 0; i < inp.size() - 1; i++) {
            peri[i] = Rect.from(inp.get(i), inp.get(i + 1));
        }
        peri[peri.length - 1] = Rect.from(inp.getLast(), inp.getFirst());

        solve();
    }

    void solve() {
        long max = 0L;
        long maxLimited = 0L;
        for (Rect rect : rects) {
            var area = rect.area();
            if (max < area) {
                max = area;
            }
            if (area > maxLimited && rect.within_peri(peri)) {
                maxLimited = area;
            }
        }
        p1 = max;
        p2 = maxLimited;
    }

    @Override
    public Object part1() {
        return p1;
    }

    @Override
    public Object part2() {
        return p2;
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

        boolean within_peri(Rect[] peri) {
            for (Rect line : peri) {
                boolean xOverlap = line.minX < maxX && line.maxX > minX;
                boolean yOverlap = line.minY < maxY && line.maxY > minY;
                if (xOverlap && yOverlap) {
                    return false;
                }
            }
            return true;
        }
    }
}
