package com.marsrover;

import com.marsrover.command.Command;
import com.marsrover.command.CommandParser;
import com.marsrover.grid.Grid;
import com.marsrover.model.Position;
import com.marsrover.model.Rover;

import java.util.List;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {
        LOGGER.info("Starting Mars Rover Simulation");

        // Grid 10x10 with obstacles at (2,2) and (3,5)
        Grid grid = new Grid(10, 10);
        grid.addObstacle(2, 2);
        grid.addObstacle(3, 5);

        // Initialize rover at (0,0,N)
        Rover rover = new Rover(new Position(0,0), Rover.Direction.NORTH, grid);

        // Example commands: M M R M L M
        String inputCmds = "MMRMLM";
        List<Command> commands = CommandParser.parse(inputCmds, rover);

        for (Command c : commands) {
            c.execute();
        }

        System.out.println(rover.statusReport());
        LOGGER.info("Simulation finished");
    }
}
