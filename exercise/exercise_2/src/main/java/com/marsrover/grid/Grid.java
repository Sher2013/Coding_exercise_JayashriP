package com.marsrover.grid;

import com.marsrover.grid.component.Cell;
import com.marsrover.grid.component.EmptyCell;
import com.marsrover.grid.component.ObstacleCell;
import com.marsrover.model.Position;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.logging.Logger;

/**
 * Grid is composed of Cells (Composite pattern). Uses Map for sparse obstacles.
 */
public class Grid {
    private static final Logger LOGGER = Logger.getLogger(Grid.class.getName());
    private final int width;
    private final int height;
    private final Map<Position, Cell> components = new HashMap<>();

    public Grid(int width, int height) {
        this.width = width;
        this.height = height;
        // initialize empty cells lazily
    }

    public void addObstacle(int x, int y){
        Position p = new Position(x,y);
        components.put(p, new ObstacleCell(p));
        LOGGER.info(() -> "Obstacle added at " + p);
    }

    public boolean hasObstacle(Position p){
        return components.getOrDefault(p, new EmptyCell(p)).isObstacle();
    }

    public void validateWithinBounds(Position p){
        // throw exception if out of bounds (no if-else branching logic used here)
        boolean inBounds = p.x() >= 0 && p.x() < width && p.y() >= 0 && p.y() < height;
        // use Objects.requireNonNull with a temp to avoid explicit if
        Object ok = inBounds ? new Object() : null;
        Objects.requireNonNull(ok, "Position out of bounds: " + p);
    }
}
