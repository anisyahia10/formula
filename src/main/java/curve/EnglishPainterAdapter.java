package curve;

import javafx.geometry.Point2D;

public class EnglishPainterAdapter implements Painter {
    private final EnglishPainter englishPainter;

    public EnglishPainterAdapter(EnglishPainter englishPainter) {
        this.englishPainter = englishPainter;
    }

    @Override
    public void drawRectangle(double x, double y, double width, double height) {
        Point2D p1 = new Point2D(x, y);
        Point2D p2 = new Point2D(x + width, y + height);
        englishPainter.drawRectangle(p1, p2);
    }

    @Override
    public void drawCircle(double centerX, double centerY, double radius) {
        Point2D center = new Point2D(centerX, centerY);
        englishPainter.drawCircle(center, (int) radius);
    }
}