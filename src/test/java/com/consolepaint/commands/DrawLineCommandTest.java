package com.consolepaint.commands;

import com.consolepaint.model.Canvas;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DrawLineCommandTest {

    @Test
    void shouldDrawHorizontalLine() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 1, 2, 5, 2, 'X').execute();

        for (int x = 1; x <= 5; x++) {
            assertEquals('X', canvas.getPixel(x, 2));
        }
    }

    @Test
    void shouldDrawVerticalLine() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 3, 1, 3, 5, 'X').execute();

        for (int y = 1; y <= 5; y++) {
            assertEquals('X', canvas.getPixel(3, y));
        }
    }

    @Test
    void shouldDrawDiagonalLine() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 1, 1, 5, 5, 'X').execute();

        for (int i = 1; i <= 5; i++) {
            assertEquals('X', canvas.getPixel(i, i));
        }
    }

    @Test
    void shouldDrawLineInReverseDirection() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 5, 5, 1, 1, 'X').execute();

        for (int i = 1; i <= 5; i++) {
            assertEquals('X', canvas.getPixel(i, i));
        }
    }

    @Test
    void shouldDrawSinglePoint() {
        Canvas canvas = new Canvas(5, 5);
        new DrawLineCommand(canvas, 2, 2, 2, 2, 'X').execute();

        assertEquals('X', canvas.getPixel(2, 2));
    }

    @Test
    void shouldDrawLineFromLeftToRight() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 1, 3, 6, 3, 'A').execute();

        assertEquals('A', canvas.getPixel(1, 3));
        assertEquals('A', canvas.getPixel(6, 3));
    }

    @Test
    void shouldDrawLineFromRightToLeft() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 6, 3, 1, 3, 'A').execute();

        assertEquals('A', canvas.getPixel(1, 3));
        assertEquals('A', canvas.getPixel(6, 3));
    }

    @Test
    void shouldDrawLineFromTopToBottom() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 2, 1, 2, 6, 'B').execute();

        assertEquals('B', canvas.getPixel(2, 1));
        assertEquals('B', canvas.getPixel(2, 6));
    }

    @Test
    void shouldDrawLineFromBottomToTop() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 2, 6, 2, 1, 'B').execute();

        assertEquals('B', canvas.getPixel(2, 1));
        assertEquals('B', canvas.getPixel(2, 6));
    }

    @Test
    void shouldDrawLineWithCustomSymbol() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 1, 1, 4, 1, '#').execute();

        assertEquals('#', canvas.getPixel(2, 1));
    }

    @Test
    void shouldDrawSteepLine() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 2, 1, 4, 7, 'X').execute();

        assertEquals('X', canvas.getPixel(2, 1));
        assertEquals('X', canvas.getPixel(4, 7));
    }

    @Test
    void shouldDrawShallowLine() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 1, 2, 7, 4, 'X').execute();

        assertEquals('X', canvas.getPixel(1, 2));
        assertEquals('X', canvas.getPixel(7, 4));
    }

    @Test
    void shouldDrawLineInNegativeSlopeDirection() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 1, 5, 5, 1, 'X').execute();

        assertEquals('X', canvas.getPixel(1, 5));
        assertEquals('X', canvas.getPixel(5, 1));
    }

    @Test
    void shouldNotChangePixelsOutsideLine() {
        Canvas canvas = new Canvas(10, 10);
        new DrawLineCommand(canvas, 1, 1, 5, 1, 'X').execute();

        assertEquals(' ', canvas.getPixel(3, 2));
    }

    @Test
    void shouldIgnorePointsOutsideCanvas() {
        Canvas canvas = new Canvas(5, 5);

        assertDoesNotThrow(
                () -> new DrawLineCommand(canvas, -2, 2, 3, 2, 'X').execute()
        );
    }

    @Test
    void shouldUndoHorizontalLine() {
        Canvas canvas = new Canvas(10, 10);
        DrawLineCommand command =
                new DrawLineCommand(canvas, 1, 2, 5, 2, 'X');

        command.execute();
        command.undo();

        for (int x = 1; x <= 5; x++) {
            assertEquals(' ', canvas.getPixel(x, 2));
        }
    }

    @Test
    void shouldUndoVerticalLine() {
        Canvas canvas = new Canvas(10, 10);
        DrawLineCommand command =
                new DrawLineCommand(canvas, 2, 1, 2, 5, 'X');

        command.execute();
        command.undo();

        for (int y = 1; y <= 5; y++) {
            assertEquals(' ', canvas.getPixel(2, y));
        }
    }

    @Test
    void shouldUndoDiagonalLine() {
        Canvas canvas = new Canvas(10, 10);
        DrawLineCommand command =
                new DrawLineCommand(canvas, 1, 1, 4, 4, 'X');

        command.execute();
        command.undo();

        for (int i = 1; i <= 4; i++) {
            assertEquals(' ', canvas.getPixel(i, i));
        }
    }

    @Test
    void shouldUndoSinglePoint() {
        Canvas canvas = new Canvas(5, 5);
        DrawLineCommand command =
                new DrawLineCommand(canvas, 2, 2, 2, 2, 'X');

        command.execute();
        command.undo();

        assertEquals(' ', canvas.getPixel(2, 2));
    }

    @Test
    void shouldAllowExecutingCommandAgain() {
        Canvas canvas = new Canvas(5, 5);
        DrawLineCommand command =
                new DrawLineCommand(canvas, 1, 1, 3, 1, 'X');

        command.execute();
        command.undo();
        command.execute();

        assertEquals('X', canvas.getPixel(2, 1));
    }
}