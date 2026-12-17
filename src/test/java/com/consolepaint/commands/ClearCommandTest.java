package com.consolepaint.commands;

import com.consolepaint.model.Canvas;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ClearCommandTest {

    @Test
    void shouldClearEmptyCanvas() {
        Canvas canvas = new Canvas(5, 5);
        new ClearCommand(canvas).execute();

        assertEquals(' ', canvas.getPixel(0, 0));
    }

    @Test
    void shouldClearFilledCanvas() {
        Canvas canvas = new Canvas(5, 5);
        canvas.setPixel(2, 2, 'X');

        new ClearCommand(canvas).execute();

        assertEquals(' ', canvas.getPixel(2, 2));
    }

    @Test
    void shouldClearAllPixels() {
        Canvas canvas = new Canvas(5, 5);

        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 5; x++) {
                canvas.setPixel(x, y, 'X');
            }
        }

        new ClearCommand(canvas).execute();

        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 5; x++) {
                assertEquals(' ', canvas.getPixel(x, y));
            }
        }
    }

    @Test
    void shouldClearDifferentSymbols() {
        Canvas canvas = new Canvas(3, 3);
        canvas.setPixel(0, 0, 'A');
        canvas.setPixel(1, 1, 'B');
        canvas.setPixel(2, 2, 'C');

        new ClearCommand(canvas).execute();

        assertEquals(' ', canvas.getPixel(0, 0));
        assertEquals(' ', canvas.getPixel(1, 1));
        assertEquals(' ', canvas.getPixel(2, 2));
    }

    @Test
    void shouldKeepCanvasWidth() {
        Canvas canvas = new Canvas(7, 4);

        new ClearCommand(canvas).execute();

        assertEquals(7, canvas.getWidth());
    }

    @Test
    void shouldKeepCanvasHeight() {
        Canvas canvas = new Canvas(7, 4);

        new ClearCommand(canvas).execute();

        assertEquals(4, canvas.getHeight());
    }

    @Test
    void shouldClearSinglePixelCanvas() {
        Canvas canvas = new Canvas(1, 1);
        canvas.setPixel(0, 0, 'X');

        new ClearCommand(canvas).execute();

        assertEquals(' ', canvas.getPixel(0, 0));
    }

    @Test
    void shouldClearCanvasWithSpecialCharacters() {
        Canvas canvas = new Canvas(3, 3);
        canvas.setPixel(0, 0, '*');
        canvas.setPixel(1, 1, '#');
        canvas.setPixel(2, 2, '@');

        new ClearCommand(canvas).execute();

        assertEquals(' ', canvas.getPixel(0, 0));
        assertEquals(' ', canvas.getPixel(1, 1));
        assertEquals(' ', canvas.getPixel(2, 2));
    }

    @Test
    void shouldAllowRepeatedClear() {
        Canvas canvas = new Canvas(3, 3);
        canvas.setPixel(1, 1, 'X');

        ClearCommand command = new ClearCommand(canvas);
        command.execute();
        command.execute();

        assertEquals(' ', canvas.getPixel(1, 1));
    }

    @Test
    void shouldUndoClear() {
        Canvas canvas = new Canvas(3, 3);
        canvas.setPixel(1, 1, 'X');

        ClearCommand command = new ClearCommand(canvas);
        command.execute();
        command.undo();

        assertEquals('X', canvas.getPixel(1, 1));
    }

    @Test
    void shouldRestoreAllPixelsAfterUndo() {
        Canvas canvas = new Canvas(3, 3);
        canvas.setPixel(0, 0, 'A');
        canvas.setPixel(1, 1, 'B');
        canvas.setPixel(2, 2, 'C');

        ClearCommand command = new ClearCommand(canvas);
        command.execute();
        command.undo();

        assertEquals('A', canvas.getPixel(0, 0));
        assertEquals('B', canvas.getPixel(1, 1));
        assertEquals('C', canvas.getPixel(2, 2));
    }

    @Test
    void shouldUndoClearOnEmptyCanvas() {
        Canvas canvas = new Canvas(3, 3);

        ClearCommand command = new ClearCommand(canvas);
        command.execute();
        command.undo();

        assertEquals(' ', canvas.getPixel(1, 1));
    }

    @Test
    void shouldNotThrowWhenUndoBeforeExecute() {
        Canvas canvas = new Canvas(3, 3);

        ClearCommand command = new ClearCommand(canvas);

        assertDoesNotThrow(command::undo);
    }

    @Test
    void shouldAllowExecuteAfterUndo() {
        Canvas canvas = new Canvas(3, 3);
        canvas.setPixel(1, 1, 'X');

        ClearCommand command = new ClearCommand(canvas);
        command.execute();
        command.undo();
        command.execute();

        assertEquals(' ', canvas.getPixel(1, 1));
    }

    @Test
    void shouldRestoreCanvasAfterMultipleClearUndoCycles() {
        Canvas canvas = new Canvas(3, 3);
        canvas.setPixel(0, 0, 'A');

        ClearCommand command = new ClearCommand(canvas);

        command.execute();
        command.undo();

        assertEquals('A', canvas.getPixel(0, 0));

        command.execute();

        assertEquals(' ', canvas.getPixel(0, 0));

        command.undo();

        assertEquals('A', canvas.getPixel(0, 0));
    }
}