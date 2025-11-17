package ca.utoronto.utm.paint.model;
import javafx.scene.canvas.GraphicsContext;
import java.util.ArrayList;

public class SquiggleCommand extends PaintCommand {
	private final ArrayList<Point> points=new ArrayList<Point>();
	
	public void add(Point p){ 
		this.points.add(p); 
		this.setChanged();
		this.notifyObservers();
	}
	public ArrayList<Point> getPoints(){ return this.points; }
	
	
	@Override
	public void execute(GraphicsContext g) {
		ArrayList<Point> points = this.getPoints();
		g.setStroke(this.getColor());
		for(int i=0;i<points.size()-1;i++){
			Point p1 = points.get(i);
			Point p2 = points.get(i+1);
			g.strokeLine(p1.x, p1.y, p2.x, p2.y);
		}
		
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Squiggle\n");

		// color + filled
		sb.append(super.toString());

		sb.append("\tpoints\n");
		for (Point p : this.getPoints()) {
			sb.append("\t\tpoint:(")
					.append(p.x).append(",")
					.append(p.y).append(")\n");
		}
		sb.append("\tend points\n");
		sb.append("EndSquiggle\n");

		return sb.toString();
	}
}
