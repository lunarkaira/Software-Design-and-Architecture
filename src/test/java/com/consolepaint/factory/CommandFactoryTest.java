package com.consolepaint.factory;

import com.consolepaint.commands.*;
import com.consolepaint.model.Canvas;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandFactoryTest {

    private Canvas canvas;
    private CommandFactory factory;

    @BeforeEach
    void setUp() {
        canvas = new Canvas(10, 10);
        factory = new CommandFactory(canvas);
    }

    @Test
    void shouldCreateLineCommand() {
        assertInstanceOf(
                DrawLineCommand.class,
                factory.createLineCommand(0, 0, 5, 5, 'X')
        );
    }

    @Test
    void shouldCreateRectangleCommand() {
        assertInstanceOf(
                DrawRectangleCommand.class,
                factory.createRectangleCommand(0, 0, 5, 5, 'X')
        );
    }

    @Test
    void shouldCreateFillCommand() {
        assertInstanceOf(
                FillCommand.class,
                factory.createFillCommand(0, 0, 'X')
        );
    }

    @Test
    void shouldCreateClearCommand() {
        assertInstanceOf(
                ClearCommand.class,
                factory.createClearCommand()
        );
    }

    @Test
    void shouldCreateLineCommandWithCorrectCoordinates() {
        factory.createLineCommand(1, 2, 5, 2, 'X').execute();

        assertEquals('X', canvas.getPixel(1, 2));
        assertEquals('X', canvas.getPixel(5, 2));
    }

    @Test
    void shouldCreateLineCommandWithCustomSymbol() {
        factory.createLineCommand(0, 0, 3, 0, '#').execute();

        assertEquals('#', canvas.getPixel(0, 0));
        assertEquals('#', canvas.getPixel(3, 0));
    }

    @Test
    void shouldCreateRectangleCommandWithCorrectCoordinates() {
        factory.createRectangleCommand(1, 1, 4, 4, 'R').execute();

        assertEquals('R', canvas.getPixel(1, 1));
        assertEquals('R', canvas.getPixel(4, 4));
    }

    @Test
    void shouldCreateRectangleCommandWithCustomSymbol() {
        factory.createRectangleCommand(2, 2, 5, 5, '*').execute();

        assertEquals('*', canvas.getPixel(2, 2));
        assertEquals('*', canvas.getPixel(5, 5));
    }

    @Test
    void shouldCreateFillCommandWithCorrectCoordinates() {
        factory.createFillCommand(5, 5, 'F').execute();

        assertEquals('F', canvas.getPixel(5, 5));
        assertEquals('F', canvas.getPixel(0, 0));
    }

    @Test
    void shouldCreateFillCommandWithCustomSymbol() {
        factory.createFillCommand(0, 0, '@').execute();

        assertEquals('@', canvas.getPixel(0, 0));
    }

    @Test
    void shouldCreateClearCommandForSameCanvas() {
        canvas.setPixel(3, 3, 'X');

        factory.createClearCommand().execute();

        assertEquals(' ', canvas.getPixel(3, 3));
    }

    @Test
    void shouldCreateIndependentCommandInstances() {
        Command first = factory.createLineCommand(0, 0, 2, 0, 'A');
        Command second = factory.createLineCommand(0, 1, 2, 1, 'B');

        assertNotSame(first, second);
    }

    @Test
    void shouldAllowExecutingSeveralCreatedCommands() {
        factory.createLineCommand(0, 0, 2, 0, 'A').execute();
        factory.createLineCommand(0, 1, 2, 1, 'B').execute();

        assertEquals('A', canvas.getPixel(0, 0));
        assertEquals('B', canvas.getPixel(0, 1));
    }

    @Test
    void shouldAllowUndoOfCreatedCommand() {
        Command command = factory.createLineCommand(0, 0, 2, 0, 'X');

        command.execute();
        command.undo();

        assertEquals(' ', canvas.getPixel(0, 0));
    }

    @Test
    void shouldAllowCreatingCommandsAfterClearingCanvas() {
        factory.createLineCommand(0, 0, 2, 0, 'X').execute();
        factory.createClearCommand().execute();

        factory.createLineCommand(0, 1, 2, 1, 'Y').execute();

        assertEquals(' ', canvas.getPixel(0, 0));
        assertEquals('Y', canvas.getPixel(0, 1));
    }
}