package de.huege.day5;

import de.huege.helpers.Day;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.stream.Gatherers;

public class Day05Solver extends Day {

    record Range(long start, long end) {
        boolean contains(long id) {
            return id >= start && id <= end;
        }

        long count() {
            return end - start + 1;
        }
    }

    public Day05Solver() {
        super(5);
    }

    @Override
    public long solvePart1(boolean isExample) {
        var lines = readInput(isExample);
        var splitIdx = lines.indexOf("");

        var ranges = lines.subList(0, splitIdx).stream()
            .map(this::parseRange)
            .toList();

        return lines.subList(splitIdx + 1, lines.size()).stream()
            .mapToLong(Long::parseLong)
            .filter(id -> ranges.stream().anyMatch(r -> r.contains(id)))
            .count();
    }

    @Override
    public long solvePart2(boolean isExample) {
        var lines = readInput(isExample);
        var splitIdx = lines.indexOf("");

        return lines.subList(0, splitIdx).stream()
            .map(this::parseRange)
            .sorted(Comparator.comparingLong(Range::start))
            .gather(Gatherers.scan(
                () -> new ArrayList<Range>(),
                (merged, range) -> {
                    if (merged.isEmpty() || merged.getLast().end < range.start - 1) {
                        merged.add(range);
                    } else {
                        var last = merged.removeLast();
                        merged.add(new Range(last.start, Math.max(last.end, range.end)));
                    }
                    return merged;
                }
            ))
            .reduce((a, b) -> b)
            .orElse(new ArrayList<>())
            .stream()
            .mapToLong(Range::count)
            .sum();
    }

    private Range parseRange(String line) {
        var parts = line.split("-");
        return new Range(Long.parseLong(parts[0]), Long.parseLong(parts[1]));
    }
}
