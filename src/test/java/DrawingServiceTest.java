import org.drawing.app.DrawingService;
import org.drawing.app.Line;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DrawingServiceTest {

    private DrawingService drawingService;

    @BeforeEach
    public void setUp() {
        this.drawingService = new DrawingService();
    }

    @Test
    public void shouldReturnCanvasForValidCoordinates() {
        //given
        String expected = """
                        |--------------------|
                        |                    |
                        |                    |
                        |                    |
                        |                    |
                        |--------------------|
                        """;

        //when
        drawingService.createCanvas(20, 4);
        String actual = drawingService.getCanvasAsString();

        //then
        assertEquals(expected, actual);
    }


    @Test
    public void shouldReturnLinesForValidCoordinatesInsideCanvas() {
        //given
        String expected = """
                |--------------------|
                |                    |
                |xxxxxx              |
                |                    |
                |                    |
                |--------------------|
                """;

        String expected1 = """
                |--------------------|
                |                    |
                |xxxxxx              |
                |     x              |
                |     x              |
                |--------------------|
                """;

        //when
        drawingService.createCanvas(20, 4);
        drawingService.drawLine(new Line(1,2,6,2), 'x');
        String actual = drawingService.getCanvasAsString();
        assertEquals(expected, actual);

        drawingService.drawLine( new Line(6, 3, 6, 4), 'x');
        String actual1 = drawingService.getCanvasAsString();

        //then
        assertEquals(expected1, actual1);
    }

    @Test
    public void shouldReturnRectangleForValidCoordinatesInsideCanvas() {
        //given
        String expected = """
                |--------------------|
                |             xxxxx  |
                |             x   x  |
                |             xxxxx  |
                |                    |
                |--------------------|
                """;

        //when
        drawingService.createCanvas(20, 4);
        drawingService.createRectangle(new Line(14, 1, 18, 3));
        String actual = drawingService.getCanvasAsString();

        //then
        assertEquals(expected, actual);
    }
    @Test
    public void shouldFillBucketForValidCoordinatesInsideCanvas() {
        //given
        String expected = """
                |--------------------|
                |oooooooooooooxxxxxoo|
                |xxxxxxooooooox   xoo|
                |     xoooooooxxxxxoo|
                |     xoooooooooooooo|
                |--------------------|
                """;
        //when
        drawingService.createCanvas(20, 4);
        drawingService.drawLine(new Line(1,2,6,2), 'x');
        drawingService.drawLine( new Line(6, 3, 6, 4), 'x');
        drawingService.createRectangle(new Line(14, 1, 18, 3));
        drawingService.bucketFill(10, 3, 'o');
        String actual = drawingService.getCanvasAsString();

        //then
        assertEquals(expected, actual);
    }

    @Test
    void shouldRejectInvalidCanvasDimensions() {
        assertThrows(IllegalArgumentException.class,
                () -> drawingService.createCanvas(0, 5));
    }

    @Test
    void shouldRejectDiagonalLine() {
        drawingService.createCanvas(20, 4);

        assertThrows(IllegalArgumentException.class,
                () -> drawingService.drawLine(
                        new Line(1, 1, 5, 4), 'x'));
    }

}
