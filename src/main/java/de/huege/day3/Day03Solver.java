package de.huege.day3;

import de.huege.helpers.Day;

public class Day03Solver extends Day {
   public Day03Solver() {
    super(3);
   }

    @Override
    public long solvePart1(boolean isExample) {
        var lines = readInput(isExample);

        long totalJoltage = 0;
        for (String bank : lines) {
            int maxJoltage = findMaxJoltage(bank);
            totalJoltage += maxJoltage;
        }

        return totalJoltage;
    }

    private int findMaxJoltage(String bank) {
        int maxJoltage = 0;

        for (int i = 0; i < bank.length(); i++) {
            for (int j = i + 1; j < bank.length(); j++) {
                int joltage = (bank.charAt(i) - '0') * 10 + (bank.charAt(j) - '0');
                maxJoltage = Math.max(maxJoltage, joltage);
            }
        }

        return maxJoltage;
    }

    @Override
    public long solvePart2(boolean isExample) {
        var lines = readInput(isExample);

        long totalJoltage = 0;
        for (String bank : lines) {
            long maxJoltage = findMaxJoltagePart2(bank, 12);
            totalJoltage += maxJoltage;
        }

        return totalJoltage;
    }

    private long findMaxJoltagePart2(String bank, int count) {
        int n = bank.length();
        int toSkip = n - count;

        StringBuilder result = new StringBuilder();
        int startPos = 0;

        for (int i = 0; i < count; i++) {
            int remainingToSelect = count - i - 1;
            int latestPossiblePos = n - remainingToSelect - 1;

            char maxDigit = '0';
            int maxPos = startPos;

            for (int j = startPos; j <= latestPossiblePos; j++) {
                if (bank.charAt(j) > maxDigit) {
                    maxDigit = bank.charAt(j);
                    maxPos = j;
                }
            }

            result.append(maxDigit);
            startPos = maxPos + 1;
        }

        return Long.parseLong(result.toString());
    }
}
