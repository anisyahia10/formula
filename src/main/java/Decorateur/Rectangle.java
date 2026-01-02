package Decorateur;

import curve.GraphicsContext;

import java.awt.*;
import java.awt.geom.Point2D;

public class Rectangle extends AbstractShape{

    Color color;

    public Rectangle(Color color, Point2D points) {
        this.color = color;
    }

    @Override
    public void draw(GraphicsContext graphicsContext) {
        return null;
    }
}
