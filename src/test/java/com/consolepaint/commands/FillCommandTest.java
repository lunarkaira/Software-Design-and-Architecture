package com.consolepaint.commands;

import com.consolepaint.model.Canvas;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FillCommandTest {

    @Test
    void shouldFillEntireEmptyCanvas() {
        Canvas canvas = new Canvas(5, 5);
        new FillCommand(canvas, 0, 0, 'X').execute();

        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 5; x++) {
                assertEquals('X', canvas.getPixel(x, y));
            }
        }
    }

    @Test
    void shouldFillSinglePixel() {
        Canvas canvas = new Canvas(1, 1);
        new FillCommand(canvas, 0, 0, 'X').execute();

        assertEquals('X', canvas.getPixel(0, 0));
    }

    @Test
    void shouldFillFromCenter() {
        Canvas canvas = new Canvas(5, 5);
        new FillCommand(canvas, 2, 2, 'A').execute();

        assertEquals('A', canvas.getPixel(2, 2));
        assertEquals('A', canvas.getPixel(0, 0));
    }

    @Test
    void shouldFillFromTopLeftCorner() {
        Canvas canvas = new Canvas(5, 5);
        new FillCommand(canvas, 0, 0, 'X').execute();

        assertEquals('X', canvas.getPixel(0, 0));
        assertEquals('X', canvas.getPixel(4, 4));
    }

    @Test
    void shouldFillFromBottomRightCorner() {
        Canvas canvas = new Canvas(5, 5);
        new FillCommand(canvas, 4, 4, 'X').execute();

        assertEquals('X', canvas.getPixel(4, 4));
        assertEquals('X', canvas.getPixel(0, 0));
    }

    @Test
    void shouldUseCustomSymbol() {
        Canvas canvas = new Canvas(3, 3);
        new FillCommand(canvas, 1, 1, '#').execute();

        assertEquals('#', canvas.getPixel(1, 1));
    }

    @Test
    void shouldNotChangeCanvasWhenSymbolAlreadyMatches() {
        Canvas canvas = new Canvas(3, 3);
        new FillCommand(canvas, 1, 1, ' ').execute();

        assertEquals(' ', canvas.getPixel(1, 1));
    }

    @Test
    void shouldIgnorePointOutsideCanvas() {
        Canvas canvas = new Canvas(3, 3);

        assertDoesNotThrow(
                () -> new FillCommand(canvas, 10, 10, 'X').execute()
        );
    }

    @Test
    void shouldIgnoreNegativeCoordinates() {
        Canvas canvas = new Canvas(3, 3);

        assertDoesNotThrow(
                () -> new FillCommand(canvas, -1, 0, 'X').execute()
        );
    }

    @Test
    void shouldFillConnectedArea() {
        Canvas canvas = new Canvas(5, 5);

        for (int y = 0; y < 5; y++) {
            canvas.setPixel(2, y, '#');
        }

        new FillCommand(canvas, 0, 0, 'X').execute();

        assertEquals('X', canvas.getPixel(0, 0));
        assertEquals('X', canvas.getPixel(1, 4));
        assertEquals('#', canvas.getPixel(2, 2));
    }

    @Test
    void shouldNotCrossVerticalBoundary() {
        Canvas canvas = new Canvas(5, 5);

        for (int y = 0; y < 5; y++) {
            canvas.setPixel(2, y, '#');
        }

        new FillCommand(canvas, 0, 0, 'X').execute();

        assertEquals(' ', canvas.getPixel(3, 0));
    }

    @Test
    void shouldNotCrossHorizontalBoundary() {
        Canvas canvas = new Canvas(5, 5);

        for (int x = 0; x < 5; x++) {
            canvas.setPixel(x, 2, '#');
        }

        new FillCommand(canvas, 0, 0, 'X').execute();

        assertEquals(' ', canvas.getPixel(0, 3));
        assertEquals('#', canvas.getPixel(2, 2));
    }

    @Test
    void shouldFillAreaWithMultipleRows() {
        Canvas canvas = new Canvas(4, 4);
        new FillCommand(canvas, 1, 1, 'A').execute();

        assertEquals('A', canvas.getPixel(1, 1));
        assertEquals('A', canvas.getPixel(1, 2));
        assertEquals('A', canvas.getPixel(2, 1));
        assertEquals('A', canvas.getPixel(2, 2));
    }

    @Test
    void shouldPreserveDifferentSymbols() {
        Canvas canvas = new Canvas(3, 3);
        canvas.setPixel(1, 0, '#');

        new FillCommand(canvas, 0, 0, 'X').execute();

        assertEquals('#', canvas.getPixel(1, 0));
        assertEquals('X', canvas.getPixel(0, 0));
    }

    @Test
    void shouldFillAreaAfterPreviousDrawing() {
        Canvas canvas = new Canvas(5, 5);

        canvas.setPixel(2, 2, '#');
        new FillCommand(canvas, 0, 0, 'X').execute();

        assertEquals('X', canvas.getPixel(0, 0));
        assertEquals('#', canvas.getPixel(2, 2));
    }

    @Test
    void shouldUndoFill() {
        Canvas canvas = new Canvas(3, 3);
        FillCommand command = new FillCommand(canvas, 1, 1, 'X');

        command.execute();
        command.undo();

        assertEquals(' ', canvas.getPixel(1, 1));
        assertEquals(' ', canvas.getPixel(0, 0));
    }

    @Test
    void shouldRestorePreviousSymbolsAfterUndo() {
        Canvas canvas = new Canvas(3, 3);
        canvas.setPixel(1, 1, '#');

        FillCommand command = new FillCommand(canvas, 0, 0, 'X');

        command.execute();
        command.undo();

        assertEquals('#', canvas.getPixel(1, 1));
        assertEquals(' ', canvas.getPixel(0, 0));
    }

    @Test
    void shouldAllowUndoWithoutExecution() {
        Canvas canvas = new Canvas(3, 3);
        FillCommand command = new FillCommand(canvas, 1, 1, 'X');

        assertDoesNotThrow(command::undo);
        assertEquals(' ', canvas.getPixel(1, 1));
    }

    @Test
    void shouldExecuteAgainAfterUndo() {
        Canvas canvas = new Canvas(3, 3);
        FillCommand command = new FillCommand(canvas, 1, 1, 'X');

        command.execute();
        command.undo();
        command.execute();

        assertEquals('X', canvas.getPixel(1, 1));
    }

    @Test
    void shouldFillEntireCanvasWithoutStackOverflow() {
        Canvas canvas = new Canvas(30, 30);

        assertDoesNotThrow(
                () -> new FillCommand(canvas, 15, 15, 'X').execute()
        );

        assertEquals('X', canvas.getPixel(29, 29));
    }
}