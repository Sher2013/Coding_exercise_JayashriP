package com.marsrover.command;

import com.marsrover.model.Rover;

import java.util.ArrayList;
import java.util.List;

public class CommandParser {

    public static List<Command> parse(String commands, Rover rover){
        List<Command> list = new ArrayList<>();
        for (char ch : commands.toCharArray()) {
            switch (ch) {
                case 'M' -> list.add(new MoveCommand(rover));
                case 'L' -> list.add(new LeftCommand(rover));
                case 'R' -> list.add(new RightCommand(rover));
                case 'S' -> list.add(new StatusCommand(rover));
                default -> { /* ignore unknown */ }
            }
        }
        return list;
    }
}
