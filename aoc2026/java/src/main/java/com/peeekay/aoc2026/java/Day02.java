package com.peeekay.aoc2026.java;

import com.peeekay.aocCommon.AOCPuzzle;
import java.util.Arrays;

public class Day02 extends AOCPuzzle {
    static final int WAYPOINT_LENGTH = 6;
    static final char[] waypoints = {'r', 'o', 'y', 'g', 'b', 'v'};
    int[] lookup = new int[128];
    long p1;

    public Day02(boolean isTest) {
        super(2026, 2, isTest);
        Arrays.fill(lookup, -1);
        for (int i = 0; i < waypoints.length; i++) {
            lookup[waypoints[i]] = i;
        }

        solve(getResourceAsString());
    }

    void solve(String inp) {
        long currentPos = 0L;
        for (var i = 0; i < inp.length(); i++) {
            char rawInstruction = inp.charAt(i);
            if (rawInstruction == System.lineSeparator().charAt(0)) {break;}
            int instruction = lookup[rawInstruction];
            int move = moves((int) (currentPos % WAYPOINT_LENGTH), instruction);
            currentPos += move;
        }
        p1 = currentPos;
    }

    static int moves(int current, int next) {
        return (next - current + WAYPOINT_LENGTH - 1) % WAYPOINT_LENGTH + 1;
    }

    @Override
    public Object part1() {
        return p1;
    }

    @Override
    public Object part2() {
        return 0L;
    }
}
