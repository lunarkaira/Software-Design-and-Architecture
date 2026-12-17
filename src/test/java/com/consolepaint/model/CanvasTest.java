package com.consolepaint.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CanvasTest {

    @Test
    void shouldCreateCanvas() {
        Canvas canvas = new Canvas(10, 5);
        assertNotNull(canvas);
    }

    @Test
    void shouldHaveCorrectWidth() {
        Canvas canvas = new Canvas(10, 5);
        assertEquals(10, canvas.getWidth());
    }

    @Test
    void shouldHaveCorrectHeight() {
        Canvas canvas = new Canvas(10, 5);
        assertEquals(5, canvas.getHeight());
    }

    @Test
    void shouldCreateOnePixelCanvas() {
        Canvas canvas = new Canvas(1, 1);
        assertEquals(1, canvas.getWidth());
        assertEquals(1, canvas.getHeight());
    }

    @Test
    void shouldRejectZeroWidth() {
        assertThrows(IllegalArgumentException.class,
                () -> new Canvas(0, 5));
    }

    @Test
    void shouldRejectZeroHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> new Canvas(5, 0));
    }

    @Test
    void shouldRejectNegativeWidth() {
        assertThrows(IllegalArgumentException.class,
                () -> new Canvas(-5, 5));
    }

    @Test
    void shouldRejectNegativeHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> new Canvas(5, -5));
    }

    @Test
    void shouldInitializePixelsWithSpaces() {
        Canvas canvas = new Canvas(5, 5);
        assertEquals(' ', canvas.getPixel(2, 2));
    }

    @Test
    void shouldSetPixel() {
        Canvas canvas = new Canvas(5, 5);
        canvas.setPixel(2, 2, 'X');
        assertEquals('X', canvas.getPixel(2, 2));
    }

    @Test
    void shouldSetPixelAtTopLeftCorner() {
        Canvas canvas = new Canvas(5, 5);
        canvas.setPixel(0, 0, 'A');
        assertEquals('A', canvas.getPixel(0, 0));
    }

    @Test
    void shouldSetPixelAtBottomRightCorner() {
        Canvas canvas = new Canvas(5, 5);
        canvas.setPixel(4, 4, 'B');
        assertEquals('B', canvas.getPixel(4, 4));
    }

    @Test
    void shouldIgnorePixelOutsideCanvas() {
        Canvas canvas = new Canvas(5, 5);
        assertDoesNotThrow(() -> canvas.setPixel(10, 10, 'X'));
    }

    @Test
    void shouldRejectReadingOutsideCanvas() {
        Canvas canvas = new Canvas(5, 5);
        assertThrows(IndexOutOfBoundsException.class,
                () -> canvas.getPixel(10, 10));
    }

    @Test
    void shouldRecognizeInsideCoordinates() {
        Canvas canvas = new Canvas(5, 5);
        assertTrue(canvas.isInside(2, 2));
    }

    @Test
    void shouldRejectNegativeCoordinates() {
        Canvas canvas = new Canvas(5, 5);
        assertFalse(canvas.isInside(-1, 2));
    }

    @Test
    void shouldRejectCoordinatesEqualToWidth() {
        Canvas canvas = new Canvas(5, 5);
        assertFalse(canvas.isInside(5, 2));
    }

    @Test
    void shouldRejectCoordinatesEqualToHeight() {
        Canvas canvas = new Canvas(5, 5);
        assertFalse(canvas.isInside(2, 5));
    }

    @Test
    void shouldClearCanvas() {
        Canvas canvas = new Canvas(5, 5);
        canvas.setPixel(2, 2, 'X');
        canvas.clear();

        assertEquals(' ', canvas.getPixel(2, 2));
    }

    @Test
    void shouldReturnCopyOfPixels() {
        Canvas canvas = new Canvas(5, 5);
        canvas.setPixel(1, 1, 'X');

        char[][] copy = canvas.getPixels();

        assertEquals('X', copy[1][1]);
    }

    @Test
    void shouldNotAllowChangingOriginalThroughCopy() {
        Canvas canvas = new Canvas(5, 5);

        char[][] copy = canvas.getPixels();
        copy[1][1] = 'X';

        assertEquals(' ', canvas.getPixel(1, 1));
    }
}