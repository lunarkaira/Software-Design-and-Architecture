package com.consolepaint.commands;

import com.consolepaint.model.Canvas;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DrawRectangleCommandTest {

    @Test
    void shouldDrawRectangle() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 1, 1, 5, 4, 'X').execute();

        assertEquals('X', canvas.getPixel(1, 1));
        assertEquals('X', canvas.getPixel(5, 4));
    }

    @Test
    void shouldDrawTopBorder() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 1, 1, 5, 4, 'X').execute();

        for (int x = 1; x <= 5; x++) {
            assertEquals('X', canvas.getPixel(x, 1));
        }
    }

    @Test
    void shouldDrawBottomBorder() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 1, 1, 5, 4, 'X').execute();

        for (int x = 1; x <= 5; x++) {
            assertEquals('X', canvas.getPixel(x, 4));
        }
    }

    @Test
    void shouldDrawLeftBorder() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 1, 1, 5, 4, 'X').execute();

        for (int y = 1; y <= 4; y++) {
            assertEquals('X', canvas.getPixel(1, y));
        }
    }

    @Test
    void shouldDrawRightBorder() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 1, 1, 5, 4, 'X').execute();

        for (int y = 1; y <= 4; y++) {
            assertEquals('X', canvas.getPixel(5, y));
        }
    }

    @Test
    void shouldNotFillRectangleInside() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 1, 1, 5, 5, 'X').execute();

        assertEquals(' ', canvas.getPixel(3, 3));
    }

    @Test
    void shouldDrawSquare() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 2, 2, 5, 5, 'S').execute();

        assertEquals('S', canvas.getPixel(2, 2));
        assertEquals('S', canvas.getPixel(5, 5));
    }

    @Test
    void shouldDrawSmallRectangle() {
        Canvas canvas = new Canvas(5, 5);
        new DrawRectangleCommand(canvas, 1, 1, 2, 2, 'X').execute();

        assertEquals('X', canvas.getPixel(1, 1));
        assertEquals('X', canvas.getPixel(2, 2));
    }

    @Test
    void shouldDrawSinglePointRectangle() {
        Canvas canvas = new Canvas(5, 5);
        new DrawRectangleCommand(canvas, 2, 2, 2, 2, 'X').execute();

        assertEquals('X', canvas.getPixel(2, 2));
    }

    @Test
    void shouldDrawVerticalRectangle() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 3, 1, 3, 5, 'V').execute();

        for (int y = 1; y <= 5; y++) {
            assertEquals('V', canvas.getPixel(3, y));
        }
    }

    @Test
    void shouldDrawHorizontalRectangle() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 1, 3, 5, 3, 'H').execute();

        for (int x = 1; x <= 5; x++) {
            assertEquals('H', canvas.getPixel(x, 3));
        }
    }

    @Test
    void shouldUseCustomSymbol() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 1, 1, 4, 4, '#').execute();

        assertEquals('#', canvas.getPixel(1, 1));
        assertEquals('#', canvas.getPixel(4, 4));
    }

    @Test
    void shouldDrawRectangleAtCanvasCorner() {
        Canvas canvas = new Canvas(5, 5);
        new DrawRectangleCommand(canvas, 0, 0, 4, 4, 'X').execute();

        assertEquals('X', canvas.getPixel(0, 0));
        assertEquals('X', canvas.getPixel(4, 4));
    }

    @Test
    void shouldIgnoreCoordinatesOutsideCanvas() {
        Canvas canvas = new Canvas(5, 5);

        assertDoesNotThrow(
                () -> new DrawRectangleCommand(
                        canvas, -2, -2, 3, 3, 'X'
                ).execute()
        );
    }

    @Test
    void shouldNotChangePixelsOutsideRectangle() {
        Canvas canvas = new Canvas(10, 10);
        new DrawRectangleCommand(canvas, 1, 1, 5, 5, 'X').execute();

        assertEquals(' ', canvas.getPixel(7, 7));
    }

    @Test
    void shouldUndoRectangle() {
        Canvas canvas = new Canvas(10, 10);
        DrawRectangleCommand command =
                new DrawRectangleCommand(canvas, 1, 1, 5, 5, 'X');

        command.execute();
        command.undo();

        assertEquals(' ', canvas.getPixel(1, 1));
        assertEquals(' ', canvas.getPixel(5, 5));
    }

    @Test
    void shouldUndoTopBorder() {
        Canvas canvas = new Canvas(10, 10);
        DrawRectangleCommand command =
                new DrawRectangleCommand(canvas, 1, 1, 5, 5, 'X');

        command.execute();
        command.undo();

        for (int x = 1; x <= 5; x++) {
            assertEquals(' ', canvas.getPixel(x, 1));
        }
    }

    @Test
    void shouldUndoBottomBorder() {
        Canvas canvas = new Canvas(10, 10);
        DrawRectangleCommand command =
                new DrawRectangleCommand(canvas, 1, 1, 5, 5, 'X');

        command.execute();
        command.undo();

        for (int x = 1; x <= 5; x++) {
            assertEquals(' ', canvas.getPixel(x, 5));
        }
    }

    @Test
    void shouldUndoSinglePointRectangle() {
        Canvas canvas = new Canvas(5, 5);
        DrawRectangleCommand command =
                new DrawRectangleCommand(canvas, 2, 2, 2, 2, 'X');

        command.execute();
        command.undo();

        assertEquals(' ', canvas.getPixel(2, 2));
    }

    @Test
    void shouldExecuteAgainAfterUndo() {
        Canvas canvas = new Canvas(10, 10);
        DrawRectangleCommand command =
                new DrawRectangleCommand(canvas, 1, 1, 4, 4, 'X');

        command.execute();
        command.undo();
        command.execute();

        assertEquals('X', canvas.getPixel(1, 1));
        assertEquals('X', canvas.getPixel(4, 4));
    }
}