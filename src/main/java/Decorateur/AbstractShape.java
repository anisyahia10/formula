package Decorateur;

import curve.GraphicsContext;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractShape implements Shape{

    List<Point2D> points = new ArrayList<>();

    @Override
    public int pointsCount() {
        return points.size();
    }

    @Override
    public Point2D point(int index) {
        return points.get(index);
    }

    @Override
    public abstract void draw(GraphicsContext graphicsContext);

    public void addPoint(Point2D point) {
        points.add(point);
    }

}
