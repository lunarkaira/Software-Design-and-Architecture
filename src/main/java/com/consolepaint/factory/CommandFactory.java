package com.consolepaint.factory;

import com.consolepaint.commands.ClearCommand;
import com.consolepaint.commands.Command;
import com.consolepaint.commands.DrawLineCommand;
import com.consolepaint.commands.DrawRectangleCommand;
import com.consolepaint.commands.FillCommand;
import com.consolepaint.model.Canvas;

public class CommandFactory {

    private final Canvas canvas;

    public CommandFactory(Canvas canvas) {
        this.canvas = canvas;
    }

    public Command createLineCommand(
            int x1, int y1, int x2, int y2, char symbol) {

        return new DrawLineCommand(canvas, x1, y1, x2, y2, symbol);
    }

    public Command createRectangleCommand(
            int x1, int y1, int x2, int y2, char symbol) {

        return new DrawRectangleCommand(canvas, x1, y1, x2, y2, symbol);
    }

    public Command createFillCommand(int x, int y, char symbol) {
        return new FillCommand(canvas, x, y, symbol);
    }

    public Command createClearCommand() {
        return new ClearCommand(canvas);
    }
}