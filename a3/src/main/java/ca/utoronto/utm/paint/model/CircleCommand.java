package ca.utoronto.utm.paint.model;
import javafx.scene.canvas.GraphicsContext;

public class CircleCommand extends PaintCommand {
	private Point centre;
	private int radius;
	
	public CircleCommand(Point centre, int radius){
		this.centre = centre;
		this.radius = radius;
	}

	public CircleCommand() {
		// extra constructor for file parser with no args
	}

	public Point getCentre() { return centre; }
	public void setCentre(Point centre) { 
		this.centre = centre; 
		this.setChanged();
		this.notifyObservers();
	}
	public int getRadius() { return radius; }
	public void setRadius(int radius) { 
		this.radius = radius; 
		this.setChanged();
		this.notifyObservers();
	}
	public void execute(GraphicsContext g){
		int x = this.getCentre().x;
		int y = this.getCentre().y;
		int radius = this.getRadius();
		if(this.isFill()){
			g.setFill(this.getColor());
			g.fillOval(x-radius, y-radius, 2*radius, 2*radius);
		} else {
			g.setStroke(this.getColor());
			g.strokeOval(x-radius, y-radius, 2*radius, 2*radius);
		}
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Circle\n");

		// color + filled from PaintCommand
		sb.append(super.toString());

		// centre + radius
		Point c = this.getCentre();
		sb.append("\tcenter:(")
				.append(c.x).append(",")
				.append(c.y).append(")\n");
		sb.append("\tradius:")
				.append(this.getRadius()).append("\n");

		sb.append("EndCircle\n");
		return sb.toString();
	}
}
