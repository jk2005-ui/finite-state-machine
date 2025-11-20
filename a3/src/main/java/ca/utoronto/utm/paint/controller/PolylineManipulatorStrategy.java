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
        // polyline ends on right click or double click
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
                e.getClickCount() >= 2 &&
                polylineCommand != null &&
                polylineCommand.getPoints().size() >= 2) {
            polylineActive = false;
            hasPreviewPoint = false;
            polylineCommand = null;
            return;
        }

        if(e.getButton() == MouseButton.PRIMARY){
            int x = (int)e.getX();
            int y = (int)e.getY();

            if(!polylineActive) {
                polylineCommand = new PolylineCommand();
                polylineCommand.addPoint(new Point(x, y));
                this.addCommand(polylineCommand);
                polylineActive = true;
                hasPreviewPoint = false;
            }
            else{
                if(hasPreviewPoint){
                    hasPreviewPoint = false;
                }
                else{
                    polylineCommand.addPoint(new Point(x, y));
                }
            }
        }
    }

    @Override
    public void mouseMoved(MouseEvent e){
        if(!polylineActive || polylineCommand == null) return;

        int x  = (int)e.getX();
        int y = (int)e.getY();

        if (!hasPreviewPoint) {
            polylineCommand.addPoint(new Point(x, y));
            hasPreviewPoint = true;
        }
        else{
            polylineCommand.updateLast(new Point(x, y));
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) { // to ensure it doesnt behave like a squiggle
    }
}
