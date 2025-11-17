package ca.utoronto.utm.paint.controller;

import ca.utoronto.utm.paint.model.PaintModel;
import ca.utoronto.utm.paint.model.Point;
import ca.utoronto.utm.paint.model.PolylineCommand;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

public class PolylineManipulatorStrategy extends ShapeManipulatorStrategy {
    private PolylineCommand polylineCommand;
    private boolean polylineActive = false;
    private boolean hasPreviewPoint = false;

    PolylineManipulatorStrategy(PaintModel paintModel) {
        super(paintModel);
    }

    @Override
    public void mousePressed(MouseEvent e){
        // right clicking or double clicking ends a polyline
        if(e.getButton() == MouseButton.SECONDARY){
            if (polylineActive){
                polylineActive = false;
                hasPreviewPoint = false;
                polylineCommand = null;
            }
            return;
        }

        if (e.getButton() == MouseButton.PRIMARY &&
        polylineActive &&
        e.getClickCount() >= 2){
            polylineActive = false;
            hasPreviewPoint = false;
            polylineCommand = null;
            return;
        }

        // left click to start or continue the polyline
        if(e.getButton() == MouseButton.PRIMARY){
            int x = (int)e.getX();
            int y = (int)e.getY();

            if(!polylineActive) {
                // start new polyline
                polylineCommand = new PolylineCommand();
                polylineCommand.addPoint(new Point(x, y));
                this.addCommand(polylineCommand);
                polylineActive = true;
                hasPreviewPoint = true;
            }
            else{
                // polyline is being already drawn
                if(hasPreviewPoint){
                    hasPreviewPoint = false; // already has previewPoint so there is no
                    // preview anymore and the last point stays in line as fixed vertex
                }
                else{
                    polylineCommand.addPoint(new Point(x, y)); // no preview so we add a vertex
                }
            }
        }
    }

    @Override
    public void mouseMoved(MouseEvent e){
        if(!polylineActive || polylineCommand == null){
            return;
        }
        int x  = (int)e.getX();
        int y = (int)e.getY();

        if (!hasPreviewPoint) {
            // first time moving after a click so we add preview point
            polylineCommand.addPoint(new Point(x, y));
            hasPreviewPoint = true;
        }
        else{
            // update last preview point to follow the mouse
            polylineCommand.updateLast(new Point(x, y));
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // Left empty so polyline doesn't behave like squiggle
    }
}
