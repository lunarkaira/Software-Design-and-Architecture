package com.consolepaint;

import com.consolepaint.controller.PaintController;
import com.consolepaint.factory.CommandFactory;
import com.consolepaint.model.Canvas;
import com.consolepaint.ui.ConsoleUI;

public class Main {

    public static void main(String[] args) {

        Canvas canvas = new Canvas(40, 15);

        PaintController controller = new PaintController(canvas);

        CommandFactory factory = new CommandFactory(canvas);

        ConsoleUI ui = new ConsoleUI(controller, factory);

        ui.start();
    }
}