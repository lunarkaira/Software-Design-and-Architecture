package com.consolepaint;

import com.consolepaint.controller.PaintController;
import com.consolepaint.factory.CommandFactory;
import com.consolepaint.model.Canvas;
import com.consolepaint.ui.ConsoleUI;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CONSOLE PAINT ===");
        System.out.println("Настройка размеров холста");

        int width = readSize(scanner, "ширину", 200);
        int height = readSize(scanner, "высоту", 100);

        Canvas canvas = new Canvas(width, height);

        PaintController controller = new PaintController(canvas);
        CommandFactory factory = new CommandFactory(canvas);

        ConsoleUI ui = new ConsoleUI(controller, factory, scanner);

        System.out.println("Холст " + width + " x " + height + " успешно создан!");

        ui.start();
    }

    private static int readSize(Scanner scanner, String name, int max) {
        while (true) {
            System.out.print("Введите " + name + " холста (1-" + max + "): ");

            try {
                int value = Integer.parseInt(scanner.nextLine().trim());

                if (value >= 1 && value <= max) {
                    return value;
                }

                System.out.println("Размер должен быть от 1 до " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число!");
            }
        }
    }
}