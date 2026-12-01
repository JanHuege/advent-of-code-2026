package de.huege.day4;

import de.huege.helpers.Day;
import de.huege.common.grids.Grid;
import de.huege.common.grids.Coordinates;
import de.huege.common.grids.Direction;

public class Day04Solver extends Day {
    public Day04Solver() {
        super(4);
    }

    @Override
    public long solvePart1(boolean isExample) {
        Grid grid = new Grid(readInput(isExample));

        int accessible = 0;
        for (Coordinates pos : grid.retrieveCoordinates('@')) {
            if (countAdjacentRolls(grid, pos) < 4) {
                accessible++;
            }
        }

        return accessible;
    }

    private int countAdjacentRolls(Grid grid, Coordinates pos) {
        int count = 0;

        for (Direction dir : Direction.ALL_DIRECTIONS) {
            Coordinates neighbor = new Coordinates(pos.row() + dir.r, pos.col() + dir.c);
            if (grid.hasTile(neighbor) && grid.getTile(neighbor) == '@') {
                count++;
            }
        }

        return count;
    }

    @Override
    public long solvePart2(boolean isExample) {
        Grid grid = new Grid(readInput(isExample));

        int totalRemoved = 0;
        boolean changed = true;

        while (changed) {
            changed = false;
            var toRemove = grid.retrieveCoordinates('@').stream()
                .filter(pos -> countAdjacentRolls(grid, pos) < 4)
                .toList();

            if (!toRemove.isEmpty()) {
                changed = true;
                totalRemoved += toRemove.size();
                toRemove.forEach(pos -> grid.replaceTile(pos, '.'));
            }
        }

        return totalRemoved;
    }
}
