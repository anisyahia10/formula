package curve;



public class FrenchPainter implements Painter {
    private final GraphicsContext graphicsContext;

    public FrenchPainter(GraphicsContext graphicsContext) {
        this.graphicsContext = graphicsContext;
    }

    @Override
    public void drawRectangle(double x, double y, double width, double height) {
        graphicsContext.strokeRect(x, y, width, height);
    }

    @Override
    public void drawCircle(double centerX, double centerY, double radius) {
        graphicsContext.strokeOval(centerX - radius, centerY - radius, 2 * radius, 2 * radius);
    }
}
