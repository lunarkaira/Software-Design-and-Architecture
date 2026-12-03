package com.consolepaint.tools;

import com.consolepaint.model.Canvas;

public class BresenhamLineStrategy implements DrawingStrategy {

    @Override
    public void draw(Canvas canvas,
                     int x1, int y1,
                     int x2, int y2,
                     char symbol) {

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
}