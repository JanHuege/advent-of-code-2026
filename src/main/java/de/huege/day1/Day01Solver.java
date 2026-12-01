package de.huege.day1;

import module java.base;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import de.huege.helpers.Day;
import de.huege.helpers.Reader;

public class Day01Solver extends Day {

    public Day01Solver() {
        super(1);
    }

    public long solvePart1(boolean isExample) {
        var lines = Reader.readAllLinesForDay(1, isExample);

        return lines.stream()
                .map(Integer::valueOf)
                .collect(Collectors.collectingAndThen(
                        Collectors.groupingBy(Function.identity(), Collectors.counting()),
                        counts -> counts.entrySet().stream()
                                .sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()
                                        .thenComparing(Map.Entry.comparingByKey()))
                                .limit(3)
                                .mapToLong(e -> e.getKey())
                                .reduce(1L, (a, b) -> a * b)));
    }

    public long solvePart2(boolean isExample) {
        var lines = Reader.readAllLinesForDay(1, isExample);

        return lines.stream()
                .map(Integer::valueOf)
                .collect(Collectors.collectingAndThen(
                        Collectors.groupingBy(Function.identity(), Collectors.counting()),
                        counts -> counts.entrySet().stream()
                                .sorted(Map.Entry.<Integer, Long>comparingByValue()
                                        .thenComparing(Map.Entry.comparingByKey()))
                                .limit(3)
                                .mapToLong(e -> e.getKey())
                                .reduce(1L, (a, b) -> a * b)));
    }
}
