package com.consolepaint.commands;

import com.consolepaint.model.Canvas;

public class ClearCommand implements Command {

    private final Canvas canvas;
    private char[][] previousState;

    public ClearCommand(Canvas canvas) {
        this.canvas = canvas;
    }

    @Override
    public void execute() {
        previousState = canvas.getPixels();
        canvas.clear();
    }

    @Override
    public void undo() {
        if (previousState == null) {
            return;
        }

        for (int y = 0; y < canvas.getHeight(); y++) {
            for (int x = 0; x < canvas.getWidth(); x++) {
                canvas.setPixel(x, y, previousState[y][x]);
            }
        }
    }
}