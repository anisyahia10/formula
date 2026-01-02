package Decorateur;

import curve.GraphicsContext;

public class CenterDecorator extends Decorator {

    double radius;

    public CenterDecorator(Shape decoratedshape) {
        super(decoratedshape);
    }

    @Override
    public GraphicsContext drawDecoration(GraphicsContext graphicsContext) {
        return null;
    }

}
