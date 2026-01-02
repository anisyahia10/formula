package Decorateur;

import curve.GraphicsContext;

import java.awt.*;
import java.util.ArrayList;

public class ShapeContainer {
    ArrayList<Shape> shapes;
    public ShapeContainer() {
        shapes = new ArrayList<>();
    }

    public void add (Shape shape){
        shapes.add(shape);
    }

    public void draw(GraphicsContext graphicsContext){
        for (Shape shape : shapes){
            shape.draw(graphicsContext);
        }
    }



}
