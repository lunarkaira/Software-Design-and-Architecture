package com.consolepaint.controller;

import com.consolepaint.commands.Command;
import com.consolepaint.model.Canvas;

import java.util.ArrayDeque;
import java.util.Deque;

public class PaintController {

    private final Canvas canvas;

    private final Deque<Command> undoStack = new ArrayDeque<>();
    private final Deque<Command> redoStack = new ArrayDeque<>();

    public PaintController(Canvas canvas) {
        this.canvas = canvas;
    }

    public void executeCommand(Command command) {
        command.execute();

        undoStack.push(command);
        redoStack.clear();
    }

    public void undo() {
        if (undoStack.isEmpty()) {
            System.out.println("Нет действий для отмены!");
            return;
        }

        Command command = undoStack.pop();
        command.undo();

        redoStack.push(command);
    }

    public void redo() {
        if (redoStack.isEmpty()) {
            System.out.println("Нет действий для повтора!");
            return;
        }

        Command command = redoStack.pop();
        command.execute();

        undoStack.push(command);
    }

    public Canvas getCanvas() {
        return canvas;
    }
}