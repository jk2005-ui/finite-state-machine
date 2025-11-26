package ca.utoronto.utm.paint.view;

import ca.utoronto.utm.paint.model.*;
import javafx.scene.canvas.GraphicsContext;

import java.util.ArrayList;

public class DrawVisitor implements PaintVisitor {

    private final GraphicsContext g;
    private final double width;
    private final double height;

    public DrawVisitor(GraphicsContext g, double width, double height) {
        this.g = g;
        this.width = width;
        this.height = height;
    }

    @Override
    public void visit(PaintModel model) {
        g.clearRect(0, 0, width, height); // Clear the canvas on initial visit
    }

    @Override
    public void visit(CircleCommand circle) {
        Point c = circle.getCentre();
        int radius = circle.getRadius();

        if (circle.isFill()) {
            g.setFill(circle.getColor());
            g.fillOval(c.x - radius, c.y - radius, 2 * radius, 2 * radius);
        } else {
            g.setStroke(circle.getColor());
            g.strokeOval(c.x - radius, c.y - radius, 2 * radius, 2 * radius);
        }
    }

    @Override
    public void visit(RectangleCommand rectangle) {
        Point topLeft = rectangle.getTopLeft();
        Point dimensions = rectangle.getDimensions();

        if (rectangle.isFill()) {
            g.setFill(rectangle.getColor());
            g.fillRect(topLeft.x, topLeft.y, dimensions.x, dimensions.y);
        } else {
            g.setStroke(rectangle.getColor());
            g.strokeRect(topLeft.x, topLeft.y, dimensions.x, dimensions.y);
        }
    }

    @Override
    public void visit(SquiggleCommand squiggle) {
        ArrayList<Point> points = squiggle.getPoints();
        if (points.size() < 2) return;

        g.setStroke(squiggle.getColor());
        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);
            g.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }
    }

    @Override
    public void visit(PolylineCommand polyline) {
        ArrayList<Point> points = polyline.getPoints();
        if (points.size() < 2) return;

        g.setStroke(polyline.getColor());
        for (int i = 0; i < points.size() - 1; i++) {
            Point p1 = points.get(i);
            Point p2 = points.get(i + 1);
            g.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }
    }
}
