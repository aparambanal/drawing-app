package org.drawing.app;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class DrawingService {

    private char[][] canvas;
    private int width;
    private int height;

    // 1. Draw Canvas
    public void createCanvas(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Canvas width and height must be positive");
        }
        this.width = width;
        this.height = height;
        canvas = new char[height + 2][width + 2];


        for (char[] row : canvas) {
            Arrays.fill(row, ' ');
        }

        // bottom line
        drawLine(new Line(0, 0, width + 1, 0), '-');
        //upper line
        drawLine(new Line(0, height + 1, width + 1, height + 1), '-');
        // left vertical line
        drawLine(new Line(0, 0, 0, height + 1), '|');
        // right vertical line
        drawLine(new Line(width + 1, 0, width + 1, height + 1), '|');
    }

    // 2. Draw horizontal or vertical line
    public void drawLine(Line line, char symbol) {
        validateCanvas();
        int x1 = line.x1();
        int x2 = line.x2();
        int y1 = line.y1();
        int y2 = line.y2();

        if (x1 != x2 && y1 != y2) {
            throw new IllegalArgumentException("Only horizontal and vertical lines are supported");
        }

        if (x1 == x2) {
            // Vertical line
            int start = Math.min(y1, y2);
            int end = Math.max(y1, y2);

            for (int y = start; y <= end; y++) {
                canvas[y][x1] = symbol;
            }

        } else {
            // Horizontal line
            int start = Math.min(x1, x2);
            int end = Math.max(x1, x2);

            for (int x = start; x <= end; x++) {
                canvas[y1][x] = symbol;
            }
        }
    }

    // 3. Draw Rectangle
    public void createRectangle(Line line) {
        validateCanvas();
        int x1 = line.x1();
        int x2 = line.x2();
        int y1 = line.y1();
        int y2 = line.y2();

        validateCoordinates(x1, y1);
        validateCoordinates(x2, y2);

        if (x1 >= x2 || y1 >= y2) {
            throw new IllegalArgumentException("Invalid rectangle coordinates");
        }

        // Top horizontal line
        drawLine(new Line(x1, y1, x2, y1), 'x');

        // Bottom horizontal line
        drawLine(new Line(x1, y2, x2, y2), 'x');

        // Left vertical line
        drawLine(new Line(x1, y1, x1, y2), 'x');

        // Right vertical line
        drawLine(new Line(x2, y1, x2, y2), 'x');
    }

    // 4. Bucket fill feature
    public void bucketFill(int x, int y, char color) {

        validateCanvas();
        validateCoordinates(x, y);

        char target = canvas[y][x];

        if (target == color || target == '|' || target == '-') {
            return;
        }

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{x, y});

        canvas[y][x] = color;

        int[][] directions = {
                {0, 1}, {0, -1},
                {1, 0}, {-1, 0}
        };

        while (!queue.isEmpty()) {

            int[] point = queue.poll();

            int currentX = point[0];
            int currentY = point[1];

            for (int[] direction : directions) {

                int nextX = currentX + direction[0];
                int nextY = currentY + direction[1];
                if (nextX >= 1 && nextX <= width && nextY >= 1 && nextY <= height
                        && canvas[nextY][nextX] == target) {

                    canvas[nextY][nextX] = color;
                    queue.offer(new int[]{nextX, nextY});
                }
            }
        }
    }

    public void printCanvas() {
        for (char[] row : canvas) {
            System.out.println(new String(row));
        }
    }
    public String getCanvasAsString() {
        StringBuilder result = new StringBuilder();
        for (char[] row : canvas) {
            result.append(row).append("\n");
        }
        return result.toString();
    }

    private void validateCanvas() {
        if (canvas == null) {
            throw new IllegalArgumentException("Create canvas first");
        }
    }

    private void validateCoordinates(int x, int y) {
        if (x < 1 || x > this.width || y < 1 || y > this.height) {
            throw new IllegalArgumentException("Coordinates outside canvas");
        }
    }
}
