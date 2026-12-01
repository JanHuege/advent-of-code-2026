package de.huege.day2;

import module java.base;
import de.huege.helpers.Day;

public class Day02Solver extends Day {

    public Day02Solver() {
        super(2);
    }

    public long solvePart1(boolean isExample) {
        var input = readInput(isExample);
        var ranges = String.join("", input).split(",");

        long sum = 0;
        for (String range : ranges) {
            if (range.trim().isEmpty()) continue;

            var parts = range.trim().split("-");
            long start = Long.parseLong(parts[0]);
            long end = Long.parseLong(parts[1]);

            for (long id = start; id <= end; id++) {
                if (isInvalidId(id)) {
                    sum += id;
                }
            }
        }

        return sum;
    }

    private boolean isInvalidId(long id) {
        String s = String.valueOf(id);
        int len = s.length();

        if (len % 2 != 0) return false;

        int half = len / 2;
        String firstHalf = s.substring(0, half);
        String secondHalf = s.substring(half);

        if (firstHalf.startsWith("0")) return false;

        return firstHalf.equals(secondHalf);
    }

    private boolean isInvalidIdPart2(long id) {
        String s = String.valueOf(id);
        int len = s.length();

        for (int patternLen = 1; patternLen <= len / 2; patternLen++) {
            if (len % patternLen != 0) continue;

            String pattern = s.substring(0, patternLen);
            if (pattern.startsWith("0")) continue;

            boolean matches = true;
            for (int i = patternLen; i < len; i += patternLen) {
                if (!s.substring(i, i + patternLen).equals(pattern)) {
                    matches = false;
                    break;
                }
            }

            if (matches) return true;
        }

        return false;
    }

    public long solvePart2(boolean isExample) {
        var input = readInput(isExample);
        var ranges = String.join("", input).split(",");

        long sum = 0;
        for (String range : ranges) {
            if (range.trim().isEmpty()) continue;

            var parts = range.trim().split("-");
            long start = Long.parseLong(parts[0]);
            long end = Long.parseLong(parts[1]);

            for (long id = start; id <= end; id++) {
                if (isInvalidIdPart2(id)) {
                    sum += id;
                }
            }
        }

        return sum;
    }
}