package Decorateur;

import curve.GraphicsContext;

import java.awt.geom.Point2D;

public interface Shape {
    public int pointsCount();
    public Point2D point(int index);
    void draw(GraphicsContext graphicsContext);
}
