package com.consolepaint.tools;

import com.consolepaint.model.Canvas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BresenhamLineStrategyTest {

    private Canvas canvas;
    private BresenhamLineStrategy strategy;

    @BeforeEach
    void setUp() {
        canvas = new Canvas(10, 10);
        strategy = new BresenhamLineStrategy();
    }

    @Test
    void shouldDrawHorizontalLine() {
        strategy.draw(canvas, 1, 2, 5, 2, 'X');

        for (int x = 1; x <= 5; x++) {
            assertEquals('X', canvas.getPixel(x, 2));
        }
    }

    @Test
    void shouldDrawVerticalLine() {
        strategy.draw(canvas, 3, 1, 3, 5, 'X');

        for (int y = 1; y <= 5; y++) {
            assertEquals('X', canvas.getPixel(3, y));
        }
    }

    @Test
    void shouldDrawDiagonalLine() {
        strategy.draw(canvas, 1, 1, 5, 5, 'X');

        for (int i = 1; i <= 5; i++) {
            assertEquals('X', canvas.getPixel(i, i));
        }
    }

    @Test
    void shouldDrawDiagonalLineInReverse() {
        strategy.draw(canvas, 5, 5, 1, 1, 'X');

        for (int i = 1; i <= 5; i++) {
            assertEquals('X', canvas.getPixel(i, i));
        }
    }

    @Test
    void shouldDrawSinglePoint() {
        strategy.draw(canvas, 4, 4, 4, 4, 'X');

        assertEquals('X', canvas.getPixel(4, 4));
    }

    @Test
    void shouldDrawLineFromLeftToRight() {
        strategy.draw(canvas, 0, 3, 5, 3, 'A');

        assertEquals('A', canvas.getPixel(0, 3));
        assertEquals('A', canvas.getPixel(5, 3));
    }

    @Test
    void shouldDrawLineFromRightToLeft() {
        strategy.draw(canvas, 5, 3, 0, 3, 'A');

        assertEquals('A', canvas.getPixel(0, 3));
        assertEquals('A', canvas.getPixel(5, 3));
    }

    @Test
    void shouldDrawLineFromTopToBottom() {
        strategy.draw(canvas, 2, 0, 2, 5, 'B');

        assertEquals('B', canvas.getPixel(2, 0));
        assertEquals('B', canvas.getPixel(2, 5));
    }

    @Test
    void shouldDrawLineFromBottomToTop() {
        strategy.draw(canvas, 2, 5, 2, 0, 'B');

        assertEquals('B', canvas.getPixel(2, 0));
        assertEquals('B', canvas.getPixel(2, 5));
    }

    @Test
    void shouldDrawSteepLine() {
        strategy.draw(canvas, 2, 1, 4, 7, 'X');

        assertEquals('X', canvas.getPixel(2, 1));
        assertEquals('X', canvas.getPixel(4, 7));
    }

    @Test
    void shouldDrawShallowLine() {
        strategy.draw(canvas, 1, 2, 7, 4, 'X');

        assertEquals('X', canvas.getPixel(1, 2));
        assertEquals('X', canvas.getPixel(7, 4));
    }

    @Test
    void shouldDrawLineWithNegativeSlope() {
        strategy.draw(canvas, 1, 5, 5, 1, 'X');

        assertEquals('X', canvas.getPixel(1, 5));
        assertEquals('X', canvas.getPixel(5, 1));
    }

    @Test
    void shouldDrawLineWithCustomSymbol() {
        strategy.draw(canvas, 0, 0, 3, 3, '#');

        assertEquals('#', canvas.getPixel(0, 0));
        assertEquals('#', canvas.getPixel(3, 3));
    }

    @Test
    void shouldNotChangePixelsOutsideLine() {
        strategy.draw(canvas, 1, 1, 4, 1, 'X');

        assertEquals(' ', canvas.getPixel(0, 0));
        assertEquals(' ', canvas.getPixel(5, 5));
    }

    @Test
    void shouldIgnorePointsOutsideCanvas() {
        assertDoesNotThrow(
                () -> strategy.draw(canvas, -2, 0, 3, 0, 'X')
        );

        assertEquals('X', canvas.getPixel(0, 0));
        assertEquals('X', canvas.getPixel(3, 0));
    }

    @Test
    void shouldDrawLineEndingOutsideCanvas() {
        assertDoesNotThrow(
                () -> strategy.draw(canvas, 2, 2, 12, 2, 'X')
        );

        assertEquals('X', canvas.getPixel(2, 2));
        assertEquals('X', canvas.getPixel(9, 2));
    }

    @Test
    void shouldDrawLineStartingOutsideCanvas() {
        strategy.draw(canvas, -3, 3, 3, 3, 'X');

        assertEquals('X', canvas.getPixel(0, 3));
        assertEquals('X', canvas.getPixel(3, 3));
    }

    @Test
    void shouldOverwriteExistingPixels() {
        canvas.setPixel(2, 2, 'A');

        strategy.draw(canvas, 2, 2, 4, 2, 'B');

        assertEquals('B', canvas.getPixel(2, 2));
    }

    @Test
    void shouldDrawLineAcrossWholeCanvas() {
        strategy.draw(canvas, 0, 0, 9, 0, 'X');

        for (int x = 0; x < 10; x++) {
            assertEquals('X', canvas.getPixel(x, 0));
        }
    }

    @Test
    void shouldDrawReverseSteepLine() {
        strategy.draw(canvas, 4, 7, 2, 1, 'X');

        assertEquals('X', canvas.getPixel(4, 7));
        assertEquals('X', canvas.getPixel(2, 1));
    }
}