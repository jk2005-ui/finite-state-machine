package ca.utoronto.utm.paint.model;

import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;

public class PolylineCommand extends PaintCommand {
    private final ArrayList<Point> points = new ArrayList<>();

    public void addPoint(Point p){
        this.points.add(p);
        this.setChanged();
        this.notifyObservers();

    }

    public ArrayList<Point> getPoints(){
        return this.points;
    }

    /**
     * update last point of preview while mouse moves
     * @param p: Point
     */
    public void updateLast(Point p){
        if (this.points.size() < 2){
            return;
        }
        Point last=this.points.get(this.points.size()-1);
        last.x = p.x;
        last.y = p.y;
        this.setChanged();
        this.notifyObservers();
    }

    @Override
    public void execute(GraphicsContext g) {
        ArrayList<Point> points=this.getPoints();
        if (points.size() < 2){
            return;
        }
        g.setStroke(this.getColor());
        for (int i = 0; i < points.size() - 1; i++){
            Point p1 =  points.get(i);
            Point p2 = points.get(i+1);
            g.strokeLine(p1.x, p1.y, p2.x, p2.y);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Polyline\n");

        // color + filled
        sb.append(super.toString());

        sb.append("\tpoints\n");
        for (Point p : this.getPoints()) {
            sb.append("\t\tpoint:(")
                    .append(p.x).append(",")
                    .append(p.y).append(")\n");
        }
        sb.append("\tend points\n");
        sb.append("EndPolyline\n");

        return sb.toString();
    }
}
