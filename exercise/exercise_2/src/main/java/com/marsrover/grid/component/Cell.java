package com.marsrover.grid.component;

import com.marsrover.model.Position;

public interface Cell {
    Position position();
    boolean isObstacle();
}
