package com.marsrover.grid.component;

import com.marsrover.model.Position;

public class EmptyCell implements Cell {
    private final Position pos;
    public EmptyCell(Position pos) { this.pos = pos; }
    @Override public Position position() { return pos; }
    @Override public boolean isObstacle() { return false; }
}
