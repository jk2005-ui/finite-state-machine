package ca.utoronto.utm.paint.model;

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

    public void updateLast(Point p){
        if (this.points.size() < 2) return;
        Point last = this.points.get(this.points.size()-1);
        last.x = p.x;
        last.y = p.y;
        this.setChanged();
        this.notifyObservers();
    }

    @Override
    public void accept(PaintVisitor visitor) {
        visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Polyline\n");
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
