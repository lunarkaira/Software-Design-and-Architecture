package com.consolepaint.model;

public class Canvas {
    private final int width;
    private final int height;
    private final char[][] pixels;

    public Canvas(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Размеры холста должны быть положительными!");
        }

        this.width = width;
        this.height = height;
        this.pixels = new char[height][width];

        clear();
    }

    public void clear() {
        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                pixels[y][x] = ' ';
            }
        }
    }

    public void setPixel(int x, int y, char symbol) {
        if (isInside(x, y)) {
            pixels[y][x] = symbol;
        }
    }

    public char getPixel(int x, int y) {
        if (!isInside(x, y)) {
            throw new IndexOutOfBoundsException("Точка находится за пределами холста!");
        }

        return pixels[y][x];
    }

    public boolean isInside(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public char[][] getPixels() {
        char[][] copy = new char[height][width];

        for (int y = 0; y < height; y++) {
            System.arraycopy(pixels[y], 0, copy[y], 0, width);
        }

        return copy;
    }
}