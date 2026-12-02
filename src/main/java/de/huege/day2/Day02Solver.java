package de.huege.day2;

import module java.base;
import de.huege.helpers.Day;
import de.huege.helpers.Reader;

public class Day02Solver extends Day {

    private static final String COLORS = "roygbv";

    public Day02Solver() {
        super(2);
    }

    public long solvePart1(boolean isExample) {
        var lines = Reader.readAllLinesForDay(2, isExample);

        return distance(lines);
    }

    public long solvePart2(boolean isExample) {
        var lines = Reader.readAllLinesForDay(2, isExample);

        return distanceGreedy(lines);
    }

    long distance(List<String> lines) {
        int pos = 0;
        long total = 0;
        for (String line : lines) {
            for (char ch : line.toCharArray()) {
                int target = COLORS.indexOf(ch);
                if (target < 0) continue;
                total += Math.floorMod(target - pos - 1, 6) + 1;
                pos = target;
            }
        }
        return total;
    }

    long distanceGreedy(List<String> lines) {
        int[] count = new int[6];
        int remaining = 0;
        for (String line : lines) {
            for (char ch : line.toCharArray()) {
                int c = COLORS.indexOf(ch);
                if (c >= 0) { count[c]++; remaining++; }
            }
        }

        int pos = 0;
        long total = 0;
        while (remaining > 0) {
            for (int k = 0; k < 6; k++) {
                int c = Math.floorMod(pos - k, 6);
                if (count[c] > 0) {
                    total += (6 - k) + 6L * (count[c] - 1);
                    remaining -= count[c];
                    count[c] = 0;
                    pos = c;
                    break;
                }
            }
        }
        return total;
    }
}
