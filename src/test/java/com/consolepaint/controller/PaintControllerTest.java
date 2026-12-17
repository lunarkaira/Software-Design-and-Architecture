package com.consolepaint.controller;

import com.consolepaint.commands.ClearCommand;
import com.consolepaint.commands.Command;
import com.consolepaint.commands.DrawLineCommand;
import com.consolepaint.model.Canvas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaintControllerTest {

    private Canvas canvas;
    private PaintController controller;

    @BeforeEach
    void setUp() {
        canvas = new Canvas(5, 5);
        controller = new PaintController(canvas);
    }

    @Test
    void shouldReturnOriginalCanvas() {
        assertSame(canvas, controller.getCanvas());
    }

    @Test
    void shouldExecuteCommand() {
        Command command = new DrawLineCommand(canvas, 0, 0, 2, 0, 'X');

        controller.executeCommand(command);

        assertEquals('X', canvas.getPixel(0, 0));
        assertEquals('X', canvas.getPixel(1, 0));
        assertEquals('X', canvas.getPixel(2, 0));
    }

    @Test
    void shouldExecuteClearCommand() {
        canvas.setPixel(1, 1, 'X');

        controller.executeCommand(new ClearCommand(canvas));

        assertEquals(' ', canvas.getPixel(1, 1));
    }

    @Test
    void shouldUndoExecutedCommand() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'X')
        );

        controller.undo();

        assertEquals(' ', canvas.getPixel(0, 0));
    }

    @Test
    void shouldRedoUndoneCommand() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'X')
        );

        controller.undo();
        controller.redo();

        assertEquals('X', canvas.getPixel(0, 0));
        assertEquals('X', canvas.getPixel(1, 0));
        assertEquals('X', canvas.getPixel(2, 0));
    }

    @Test
    void shouldUndoOnlyLastCommand() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'A')
        );
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 1, 2, 1, 'B')
        );

        controller.undo();

        assertEquals('A', canvas.getPixel(0, 0));
        assertEquals(' ', canvas.getPixel(0, 1));
    }

    @Test
    void shouldUndoCommandsInReverseOrder() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'A')
        );
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 1, 2, 1, 'B')
        );

        controller.undo();
        controller.undo();

        assertEquals(' ', canvas.getPixel(0, 0));
        assertEquals(' ', canvas.getPixel(0, 1));
    }

    @Test
    void shouldRedoCommandsInOriginalOrder() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'A')
        );
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 1, 2, 1, 'B')
        );

        controller.undo();
        controller.undo();

        controller.redo();
        controller.redo();

        assertEquals('A', canvas.getPixel(0, 0));
        assertEquals('B', canvas.getPixel(0, 1));
    }

    @Test
    void shouldDoNothingWhenUndoStackIsEmpty() {
        assertDoesNotThrow(() -> controller.undo());
    }

    @Test
    void shouldDoNothingWhenRedoStackIsEmpty() {
        assertDoesNotThrow(() -> controller.redo());
    }

    @Test
    void shouldClearRedoStackAfterNewCommand() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'A')
        );

        controller.undo();

        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 1, 2, 1, 'B')
        );

        controller.redo();

        assertEquals(' ', canvas.getPixel(0, 0));
        assertEquals('B', canvas.getPixel(0, 1));
    }

    @Test
    void shouldAllowMultipleUndoAndRedoCycles() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'X')
        );

        controller.undo();
        controller.redo();
        controller.undo();
        controller.redo();

        assertEquals('X', canvas.getPixel(0, 0));
    }

    @Test
    void shouldUndoAndRedoClearCommand() {
        canvas.setPixel(1, 1, 'X');

        controller.executeCommand(new ClearCommand(canvas));
        controller.undo();

        assertEquals('X', canvas.getPixel(1, 1));

        controller.redo();

        assertEquals(' ', canvas.getPixel(1, 1));
    }

    @Test
    void shouldKeepCanvasDimensionsAfterUndo() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'X')
        );

        controller.undo();

        assertEquals(5, controller.getCanvas().getWidth());
        assertEquals(5, controller.getCanvas().getHeight());
    }

    @Test
    void shouldAllowUndoAfterRedo() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'X')
        );

        controller.undo();
        controller.redo();
        controller.undo();

        assertEquals(' ', canvas.getPixel(0, 0));
    }

    @Test
    void shouldNotRedoCommandAfterNewCommand() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'A')
        );

        controller.undo();

        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 2, 2, 2, 'B')
        );

        controller.redo();

        assertEquals(' ', canvas.getPixel(0, 0));
        assertEquals('B', canvas.getPixel(0, 2));
    }

    @Test
    void shouldExecuteSeveralCommands() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'A')
        );
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 1, 2, 1, 'B')
        );
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 2, 2, 2, 'C')
        );

        assertEquals('A', canvas.getPixel(0, 0));
        assertEquals('B', canvas.getPixel(0, 1));
        assertEquals('C', canvas.getPixel(0, 2));
    }

    @Test
    void shouldUndoAllCommands() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'A')
        );
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 1, 2, 1, 'B')
        );

        controller.undo();
        controller.undo();

        assertEquals(' ', canvas.getPixel(0, 0));
        assertEquals(' ', canvas.getPixel(0, 1));
    }

    @Test
    void shouldRedoAllCommandsAfterUndo() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'A')
        );
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 1, 2, 1, 'B')
        );

        controller.undo();
        controller.undo();
        controller.redo();
        controller.redo();

        assertEquals('A', canvas.getPixel(0, 0));
        assertEquals('B', canvas.getPixel(0, 1));
    }

    @Test
    void shouldKeepCanvasReferenceAfterOperations() {
        controller.executeCommand(
                new DrawLineCommand(canvas, 0, 0, 2, 0, 'X')
        );

        controller.undo();
        controller.redo();

        assertSame(canvas, controller.getCanvas());
    }
}