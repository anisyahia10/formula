package curve;

public class Canvas {
    private double width;
    private double height;
    private GraphicsContext graphicsContext;

    public Canvas(double width, double height) {
        this.width = width;
        this.height = height;
        this.graphicsContext = new GraphicsContext();
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public GraphicsContext getGraphicsContext2D() {
        return graphicsContext;
    }
}
