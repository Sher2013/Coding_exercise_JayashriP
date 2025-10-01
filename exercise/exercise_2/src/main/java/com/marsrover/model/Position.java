package com.marsrover.model;

import java.util.Objects;

public record Position(int x, int y) {
    public Position translate(int dx, int dy) {
        return new Position(x + dx, y + dy);
    }
    @Override public String toString() { return "(" + x + "," + y + ")"; }
}
