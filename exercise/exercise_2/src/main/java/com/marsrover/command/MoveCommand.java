package com.marsrover.command;

import com.marsrover.model.Rover;

import java.util.logging.Logger;

public class MoveCommand implements Command {
    private static final Logger LOGGER = Logger.getLogger(MoveCommand.class.getName());
    private final Rover rover;

    public MoveCommand(Rover rover) {
        this.rover = rover;
    }

    @Override
    public void execute() {
        try {
            rover.moveForward();
        } catch (Exception e) {
            LOGGER.info(() -> "Move blocked: " + e.getMessage());
        }
    }
}
