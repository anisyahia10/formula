package curve;

import javafx.geometry.Point2D;
import javafx.scene.canvas.GraphicsContext;

public class EnglishPainter {
    private final GraphicsContext graphicsContext;

    public EnglishPainter(GraphicsContext graphicsContext) {
        this.graphicsContext = graphicsContext;
    }

    public void drawRectangle(Point2D p1, Point2D p2) {
        // Dessine un rectangle en utilisant deux points opposés
        graphicsContext.strokeRect(p1.getX(), p1.getY(), p2.getX() - p1.getX(), p2.getY() - p1.getY());
    }

    public void drawCircle(Point2D center, int radius) {
        // Dessine un cercle en utilisant le centre et le rayon
        graphicsContext.strokeOval(center.getX() - radius, center.getY() - radius, 2 * radius, 2 * radius);
    }
}