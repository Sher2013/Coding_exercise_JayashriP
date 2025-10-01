package com.marsrover.command;

import com.marsrover.model.Rover;

public class StatusCommand implements Command {
    private final Rover rover;
    public StatusCommand(Rover rover) { this.rover = rover; }

    @Override
    public void execute() { System.out.println(rover.statusReport()); }
}
