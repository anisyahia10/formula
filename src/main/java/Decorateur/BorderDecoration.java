package Decorateur;

import curve.GraphicsContext;

public class BorderDecoration extends Decorator {

    double radius;

    public BorderDecoration(Shape decoratedshape) {
        super(decoratedshape);
    }

    @Override
    public GraphicsContext drawDecoration(GraphicsContext graphicsContext) {
        return null;
    }
}
