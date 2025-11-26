package ca.utoronto.utm.paint.model;

import java.util.ArrayList;
import java.util.Observable;
import java.util.Observer;

public class PaintModel extends Observable implements Observer {

	public void addCommand(PaintCommand command){
		this.commands.add(command);
		command.addObserver(this);
		this.setChanged();
		this.notifyObservers();
	}
	
	private final ArrayList<PaintCommand> commands = new ArrayList<PaintCommand>();

	public void accept(PaintVisitor visitor) {
		visitor.visit(this); // let visitor see model
		for (PaintCommand c : this.commands) { // visit each command
			c.accept(visitor);
		}
	}

	/**
	 * We Observe our model components, the PaintCommands
	 */
	@Override
	public void update(Observable o, Object arg) {
		this.setChanged();
		this.notifyObservers();
	}

	/**
	 * @return the PaintFileFormat String for this model to save the file
	 */
	public String getPaintFileString() {
		StringBuilder sb = new StringBuilder();
		sb.append("Paint Save File Version 1.0\n");
		for (PaintCommand command : this.commands) {
			sb.append(command.toString());
		}
		sb.append("End Paint Save File\n");
		return sb.toString();
	}
}
