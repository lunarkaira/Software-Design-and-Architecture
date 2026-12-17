package com.consolepaint.ui;

import com.consolepaint.commands.Command;
import com.consolepaint.controller.PaintController;
import com.consolepaint.factory.CommandFactory;
import com.consolepaint.model.Canvas;

import java.util.Scanner;

public class ConsoleUI {

    private final PaintController controller;
    private final CommandFactory factory;
    private final Scanner scanner;

    public ConsoleUI(PaintController controller, CommandFactory factory) {
    this(controller, factory, new Scanner(System.in));
}

    public ConsoleUI(
            PaintController controller,
            CommandFactory factory,
            Scanner scanner) {

        this.controller = controller;
        this.factory = factory;
        this.scanner = scanner;
    }

    public void start() {
        System.out.println("Тест русского языка");
        
        boolean running = true;

        System.out.println("=== CONSOLE PAINT ===");

        while (running) {
            printCanvas();
            printMenu();

            System.out.print("Выберите действие: ");
            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1" -> drawLine();
                    case "2" -> drawRectangle();
                    case "3" -> fill();
                    case "4" -> clear();
                    case "5" -> controller.undo();
                    case "6" -> controller.redo();
                    case "0" -> running = false;
                    default -> System.out.println("Неизвестная команда!");
                }
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите корректное число!");
            }
        }

        System.out.println("Работа завершена!");
    }

    private void printMenu() {
        System.out.println("\n--- МЕНЮ ---");
        System.out.println("1. Нарисовать линию");
        System.out.println("2. Нарисовать прямоугольник");
        System.out.println("3. Заливка");
        System.out.println("4. Очистить холст");
        System.out.println("5. Отменить действие");
        System.out.println("6. Повторить действие");
        System.out.println("0. Выход");
    }

    private void printCanvas() {
        Canvas canvas = controller.getCanvas();

        System.out.println("\n--- ХОЛСТ ---");

        for (int y = 0; y < canvas.getHeight(); y++) {
            for (int x = 0; x < canvas.getWidth(); x++) {
                System.out.print(canvas.getPixel(x, y));
            }
            System.out.println();
        }
    }

    private void drawLine() {
        System.out.println("Введите x1, y1, x2, y2:");
        int x1 = readInt();
        int y1 = readInt();
        int x2 = readInt();
        int y2 = readInt();

        char symbol = readSymbol();

        Command command = factory.createLineCommand(
                x1, y1, x2, y2, symbol
        );

        controller.executeCommand(command);
    }

    private void drawRectangle() {
        System.out.println("Введите x1, y1, x2, y2:");
        int x1 = readInt();
        int y1 = readInt();
        int x2 = readInt();
        int y2 = readInt();

        char symbol = readSymbol();

        Command command = factory.createRectangleCommand(
                x1, y1, x2, y2, symbol
        );

        controller.executeCommand(command);
    }

    private void fill() {
        System.out.println("Введите координаты точки x, y:");
        int x = readInt();
        int y = readInt();

        char symbol = readSymbol();

        Command command = factory.createFillCommand(x, y, symbol);

        controller.executeCommand(command);
    }

    private void clear() {
        controller.executeCommand(factory.createClearCommand());
    }

    private int readInt() {
        return Integer.parseInt(scanner.nextLine().trim());
    }

    private char readSymbol() {
        System.out.print("Введите символ рисования: ");
        String input = scanner.nextLine();

        if (input.isEmpty()) {
            return '*';
        }

        return input.charAt(0);
    }
}