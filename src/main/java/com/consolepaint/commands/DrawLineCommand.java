package com.consolepaint.commands;

import com.consolepaint.model.Canvas;

public class DrawLineCommand implements Command {

    private final Canvas canvas;
    private final int x1;
    private final int y1;
    private final int x2;
    private final int y2;
    private final char symbol;

    public DrawLineCommand(Canvas canvas, int x1, int y1,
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
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);

        int sx = x1 < x2 ? 1 : -1;
        int sy = y1 < y2 ? 1 : -1;

        int error = dx - dy;

        int x = x1;
        int y = y1;

        while (true) {
            canvas.setPixel(x, y, symbol);

            if (x == x2 && y == y2) {
                break;
            }

            int error2 = 2 * error;

            if (error2 > -dy) {
                error -= dy;
                x += sx;
            }

            if (error2 < dx) {
                error += dx;
                y += sy;
            }
        }
    }

    @Override
    public void undo() {
        // Пока очищаем точки линии пробелами.
        // Позже добавим полноценное восстановление предыдущего состояния.
        int dx = Math.abs(x2 - x1);
        int dy = Math.abs(y2 - y1);

        int sx = x1 < x2 ? 1 : -1;
        int sy = y1 < y2 ? 1 : -1;

        int error = dx - dy;

        int x = x1;
        int y = y1;

        while (true) {
            canvas.setPixel(x, y, ' ');

            if (x == x2 && y == y2) {
                break;
            }

            int error2 = 2 * error;

            if (error2 > -dy) {
                error -= dy;
                x += sx;
            }

            if (error2 < dx) {
                error += dx;
                y += sy;
            }
        }
    }
}