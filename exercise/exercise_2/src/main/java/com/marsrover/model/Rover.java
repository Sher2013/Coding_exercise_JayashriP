package com.marsrover.model;

import com.marsrover.grid.Grid;

import java.util.logging.Logger;

/**
 * Rover model. Direction enum embedded to keep related behaviour encapsulated.
 * Avoids if-else for turning by mapping to next directions.
 */
public class Rover {
    private static final Logger LOGGER = Logger.getLogger(Rover.class.getName());

    public enum Direction {
        NORTH(0,1), EAST(1,0), SOUTH(0,-1), WEST(-1,0);

        private final int dx;
        private final int dy;
        private Direction left;
        private Direction right;

        static {
            NORTH.left = WEST; NORTH.right = EAST;
            EAST.left = NORTH; EAST.right = SOUTH;
            SOUTH.left = EAST; SOUTH.right = WEST;
            WEST.left = SOUTH; WEST.right = NORTH;
        }

        Direction(int dx, int dy) { this.dx = dx; this.dy = dy; }
        public int dx() { return dx; }
        public int dy() { return dy; }
        public Direction turnLeft() { return left; }
        public Direction turnRight() { return right; }
        public String nameFull() {
            return switch(this) {
                case NORTH -> "North";
                case EAST -> "East";
                case SOUTH -> "South";
                case WEST -> "West";
            };
        }
    }

    private Position position;
    private Direction direction;
    private final Grid grid;

    public Rover(Position start, Direction dir, Grid grid) {
        this.position = start;
        this.direction = dir;
        this.grid = grid;
    }

    public Position position() { return position; }
    public Direction direction() { return direction; }

    public void moveForward(){
        Position next = position.translate(direction.dx(), direction.dy());
        grid.validateWithinBounds(next);
        boolean blocked = grid.hasObstacle(next);
        // use exception to avoid if-else: Objects.requireNonNull-like trick
        if (blocked) throw new IllegalStateException("Obstacle at " + next);
        this.position = next;
        LOGGER.info(() -> "Moved to " + position);
    }

    public void turnLeft() {
        this.direction = this.direction.turnLeft();
        LOGGER.info(() -> "Turned left. Now facing " + direction);
    }

    public void turnRight() {
        this.direction = this.direction.turnRight();
        LOGGER.info(() -> "Turned right. Now facing " + direction);
    }

    public String statusReport() {
        return "Rover is at " + position + " facing " + direction.nameFull() + ".";
    }
}
