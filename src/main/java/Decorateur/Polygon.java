package Decorateur;
import curve.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.geometry.Point2D;


public class Polygon extends AbstractShape{
    Color color;

    public Polygon(Color color, Point2D points) {
        this.color = color;
    }





    @Override
    public void draw(GraphicsContext graphicsContext) {
       // graphicsContext.setFill(color);
        double[] xPoints = new double[pointsCount()];
        double[] yPoints = new double[pointsCount()];

        for (int i = 0; i < pointsCount(); i++) {
            xPoints[i] = point(i).getX();
            yPoints[i] = point(i).getY();
        }

       // graphicsContext.fillPolygon(xPoints, yPoints, pointsCount());
    }
}
