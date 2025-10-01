package com.marsrover.grid.component;

import com.marsrover.model.Position;

public class ObstacleCell implements Cell {
    private final Position pos;
    public ObstacleCell(Position pos) { this.pos = pos; }
    @Override public Position position() { return pos; }
    @Override public boolean isObstacle() { return true; }
}
