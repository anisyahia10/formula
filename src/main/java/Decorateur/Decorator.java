package Decorateur;

import curve.GraphicsContext;

import java.awt.geom.Point2D;

public abstract class Decorator implements Shape{
    private Shape decoratedshape;

    public Decorator(Shape decoratedshape) {
        this.decoratedshape = decoratedshape;
    }

    @Override
    public int pointsCount() {
        return decoratedshape.pointsCount();
    }

    @Override
    public Point2D point(int index) {
        return decoratedshape.point(index);
    }

    @Override
    public void draw(GraphicsContext graphicsContext) {
        return decoratedshape.draw(graphicsContext);
    }

    public abstract GraphicsContext drawDecoration(GraphicsContext graphicsContext);

}
