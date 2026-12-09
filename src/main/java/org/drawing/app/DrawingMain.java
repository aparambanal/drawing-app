package org.drawing.app;

import java.util.Scanner;

public class DrawingMain {
    private final DrawingService drawingService;

    public DrawingMain(DrawingService drawingService) {
        this.drawingService = drawingService;
    }

    public static void main(String[] args) {
        DrawingMain drawingMain = new DrawingMain(new DrawingService());
        drawingMain.startDraw();
    }

    public void startDraw() {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) {
                continue;
            }

            String[] arguments = input.split("\\s+");
            try {
                switch (arguments[0].toUpperCase()) {

                    case "C" -> {
                        validateLength(arguments, 3);
                        drawingService.createCanvas(
                                Integer.parseInt(arguments[1]),
                                Integer.parseInt(arguments[2])
                        );
                        drawingService.printCanvas();
                    }

                    case "L" -> {
                        validateLength(arguments, 5);
                        Line line = new Line(Integer.parseInt(arguments[1]),
                                Integer.parseInt(arguments[2]),
                                Integer.parseInt(arguments[3]),
                                Integer.parseInt(arguments[4]));
                        drawingService.drawLine(line, 'x');
                        drawingService.printCanvas();
                    }

                    case "R" -> {
                        validateLength(arguments, 5);
                        Line line = new Line(Integer.parseInt(arguments[1]),
                                Integer.parseInt(arguments[2]),
                                Integer.parseInt(arguments[3]),
                                Integer.parseInt(arguments[4]));
                        drawingService.createRectangle(line);

                        drawingService.printCanvas();
                    }

                    case "B" -> {
                        validateLength(arguments, 4);
                        drawingService.bucketFill(
                                Integer.parseInt(arguments[1]),
                                Integer.parseInt(arguments[2]),
                                arguments[3].charAt(0)
                        );
                        drawingService.printCanvas();
                    }

                    case "Q" -> {
                        return;
                    }

                    default -> System.out.println("Invalid command");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private void validateLength(String[] arguments, int expected) {
        if (arguments.length != expected) {
            throw new IllegalArgumentException("Invalid number of arguments");
        }
    }

}