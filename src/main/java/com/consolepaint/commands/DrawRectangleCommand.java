package com.consolepaint.commands;

import com.consolepaint.model.Canvas;

public class DrawRectangleCommand implements Command {

    private final Canvas canvas;
    private final int x1;
    private final int y1;
    private final int x2;
    private final int y2;
    private final char symbol;

    public DrawRectangleCommand(Canvas canvas, int x1, int y1,
                                int x2, int y2, char symbol) {
        this.canvas = canvas;
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
        this.symbol = symbol;
    }

    @Override
    public void execute() {
        for (int x = x1; x <= x2; x++) {
            canvas.setPixel(x, y1, symbol);
            canvas.setPixel(x, y2, symbol);
        }

        for (int y = y1; y <= y2; y++) {
            canvas.setPixel(x1, y, symbol);
            canvas.setPixel(x2, y, symbol);
        }
    }

    @Override
    public void undo() {
        for (int x = x1; x <= x2; x++) {
            canvas.setPixel(x, y1, ' ');
            canvas.setPixel(x, y2, ' ');
        }

        for (int y = y1; y <= y2; y++) {
            canvas.setPixel(x1, y, ' ');
            canvas.setPixel(x2, y, ' ');
        }
    }
}