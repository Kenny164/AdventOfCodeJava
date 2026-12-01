package com.peeekay.aoc2026.java;

import com.peeekay.aocCommon.AOCPuzzle;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

public class Day01 extends AOCPuzzle {
    Map<String, Integer> containers = new HashMap<>();

    public Day01(boolean isTest) {
        super(2026, 1, isTest);
        solve(resourceAsList());
    }

    void solve(List<String> inp) {
        for (int i = 0; i < inp.size(); i++) {
            containers.put(inp.get(i), containers.getOrDefault(inp.get(i), 0) + 1);
        }
    }

    @Override
    public Object part1() {
        return containers.entrySet().stream()
        .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
        .limit(3)
        .reduce(1L,
            (acc, entry) -> acc * Integer.parseInt(entry.getKey()),
            (a, b) -> a * b);
    }

    @Override
    public Object part2() {
        return containers.entrySet().stream()
        .sorted(Map.Entry.<String, Integer>comparingByValue())
        .limit(3)
        .reduce(1L,
            (acc, entry) -> acc * Integer.parseInt(entry.getKey()),
            (a, b) -> a * b);
    }
}
