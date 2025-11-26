package ca.utoronto.utm.paint.model;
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
	public void accept(PaintVisitor visitor) {
		visitor.visit(this);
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
