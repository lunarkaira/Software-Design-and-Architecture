package com.consolepaint.commands;

import com.consolepaint.model.Canvas;

import java.util.ArrayDeque;
import java.util.Queue;

public class FillCommand implements Command {

    private final Canvas canvas;
    private final int startX;
    private final int startY;
    private final char symbol;

    private char[][] previousState;

    public FillCommand(Canvas canvas, int startX, int startY, char symbol) {
        this.canvas = canvas;
        this.startX = startX;
        this.startY = startY;
        this.symbol = symbol;
    }

    @Override
    public void execute() {
        if (!canvas.isInside(startX, startY)) {
            return;
        }

        previousState = canvas.getPixels();

        char target = canvas.getPixel(startX, startY);

        if (target == symbol) {
            return;
        }

        Queue<int[]> queue = new ArrayDeque<>();
        queue.add(new int[]{startX, startY});

        while (!queue.isEmpty()) {
            int[] point = queue.poll();

            int x = point[0];
            int y = point[1];

            if (!canvas.isInside(x, y) || canvas.getPixel(x, y) != target) {
                continue;
            }

            canvas.setPixel(x, y, symbol);

            queue.add(new int[]{x + 1, y});
            queue.add(new int[]{x - 1, y});
            queue.add(new int[]{x, y + 1});
            queue.add(new int[]{x, y - 1});
        }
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