package com.consolepaint.commands;

public interface Command {

    void execute();

    void undo();
}