package com.marsrover.exception;

public class RoverException extends RuntimeException {
    public RoverException(String msg) { super(msg); }
    public RoverException(String msg, Throwable cause) { super(msg, cause); }
}
