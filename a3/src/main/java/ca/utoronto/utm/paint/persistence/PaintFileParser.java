package ca.utoronto.utm.paint.persistence;

import ca.utoronto.utm.paint.model.*;
import javafx.scene.paint.Color;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/**
 * Parse a file in Version 1.0 PaintSaveFile format. An instance of this class
 * understands the paint save file format, storing information about
 * its effort to parse a file. After a successful parse, an instance
 * will have an ArrayList of PaintCommand suitable for rendering.
 * If there is an error in the parse, the instance stores information
 * about the error. For more on the format of Version 1.0 of the paint 
 * save file format, see the associated documentation.
 *
 * @author
 *
 */
public class PaintFileParser {
	private int lineNumber = 0; // the current line being parsed
	private String errorMessage =""; // error encountered during parse
	private PaintModel paintModel;
	private boolean isParsed=false; // whether the parse succeeded
	/**
	 * Below are Patterns used in parsing
	 */
	private Pattern pFileStart=Pattern.compile("^PaintSaveFileVersion1.0$");
	private Pattern pFileEnd=Pattern.compile("^EndPaintSaveFile$");

	private Pattern pCircleStart=Pattern.compile("^Circle$");
	private Pattern pCircleEnd=Pattern.compile("^EndCircle$");

	private Pattern pRectangleStart=Pattern.compile("^Rectangle$");
	private Pattern pRectangleEnd=Pattern.compile("^EndRectangle$");

	private Pattern pSquiggleStart=Pattern.compile("^Squiggle$");
	private Pattern pSquiggleEnd=Pattern.compile("^EndSquiggle$");

	private Pattern pPolylineStart=Pattern.compile("^Polyline$");
	private Pattern pPolylineEnd=Pattern.compile("^EndPolyline$");

	private Pattern pColor = Pattern.compile("^color:(\\d+),(\\d+),(\\d+)$");
	private Pattern pfilled = Pattern.compile("^filled:(true|false)$");
	private Pattern pCenter = Pattern.compile("^center:\\((-?\\d+),(-?\\d+)\\)$");
	private Pattern pRadius = Pattern.compile("^radius:(\\d+)$");
	private Pattern pP1 = Pattern.compile("^p1:\\((-?\\d+),(-?\\d+)\\)$");
	private Pattern pP2 = Pattern.compile("^p2:\\((-?\\d+),(-?\\d+)\\)$");
	private Pattern pPointsStart = Pattern.compile("^points$");
	private Pattern pPointsEnd = Pattern.compile("^endpoints$");
	private Pattern pPoint = Pattern.compile("^point:\\((-?\\d+),(-?\\d+)\\)$");
	// ADD MORE!!

	/**
	 * Store an appropriate error message in this, including
	 * lineNumber where the error occurred.
	 * @param mesg
	 */
	private void error(String mesg){
		this.errorMessage = "Error in line "+lineNumber+" "+mesg;
	}

	/**
	 *
	 * @return the error message resulting from an unsuccessful parse
	 */
	public String getErrorMessage(){
		return this.errorMessage;
	}

	/**
	 * @return the PaintModel associated with parsing the file
	 */

	public PaintModel getPaintModel() { return this.paintModel; }

	/**
	 * @return whether the file parsed successfully
	 */
	public boolean isParsed(){
		return this.isParsed;
	}

	/**
	 * Parse the specified file
	 * @param fileName
	 * @return
	 */
	public boolean parse(String fileName){
		boolean retVal = false;
		BufferedReader br = null;
		try {
			br = new BufferedReader(new FileReader(fileName));
			PaintModel pm = new PaintModel();
			retVal = this.parse(br, pm);
		} catch (FileNotFoundException e) {
			error("File Not Found: "+fileName);
		} finally {
			try { br.close(); } catch (Exception e){};
		}
		this.isParsed = retVal;
		return retVal;
	}


	/**
	 * Parse the inputStream as a Paint Save File Format file.
	 * The result of the parse is stored as an ArrayList of Paint command.
	 * If the parse was not successful, this.errorMessage is appropriately
	 * set, with a useful error message.
	 *
	 * @param inputStream the open file to parse
	 * @param paintModel the paint model to add the commands to
	 * @return whether the complete file was successfully parsed
	 */
	public boolean parse(BufferedReader inputStream, PaintModel paintModel) {
		this.paintModel = paintModel;
		this.errorMessage="";

		// During the parse, we will be building one of the
		// following commands. As we parse the file, we modify
		// the appropriate command.

		CircleCommand circleCommand = null;
		RectangleCommand rectangleCommand = null;
		SquiggleCommand squiggleCommand = null;
		PolylineCommand polylineCommand = null;

		try {
			int state=0; Matcher m; String l;

			this.lineNumber=0;
			while ((l = inputStream.readLine()) != null) {
				this.lineNumber++;
				l = l.replaceAll("\\s+",""); // normalising whitespace
				if (l.equals("")){
					continue;
				}
				System.out.println(lineNumber+" "+l+" "+state);

				switch(state){

					case 0: // file start
						m=pFileStart.matcher(l);
						if(m.matches()){
							state=1;
							break;
						}
						error("Expected Start of Paint Save File");
						return false;

					case 1: // Looking for the start of a new object or end of the save file
						m=pCircleStart.matcher(l);
						if(m.matches()){
							circleCommand = new CircleCommand();
							state=2;
							break;
						}
						m = pRectangleStart.matcher(l);
						if(m.matches()){
							rectangleCommand = new RectangleCommand();
							state = 7;
							break;
						}
						m = pSquiggleStart.matcher(l);
						if(m.matches()){
							squiggleCommand = new SquiggleCommand();
							state=12;
							break;
						}
						m = pPolylineStart.matcher(l);
						if(m.matches()){
							polylineCommand = new PolylineCommand();
							state=17;
							break;
						}
						m = pFileEnd.matcher(l);
						if(m.matches()){
							state = 22;
							break;
						}
						error("Expected Start of Shape or End Paint Save File");
						return false;

					// Circle
					case 2: // circle colour
						m = pColor.matcher(l);
						if(m.matches()){
							int r = Integer.parseInt(m.group(1));
							int g = Integer.parseInt(m.group(2));
							int b = Integer.parseInt(m.group(3));
							if (r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255) {
								error("Expected Circle color");
								return false;
							}
							circleCommand.setColor(Color.rgb(r, g, b));
							state=3;
							break;
						}
						error("Expected Circle color");
						return false;

					case 3: // circle filled
						m = pfilled.matcher(l);
						if(m.matches()){
							boolean filled = Boolean.parseBoolean(m.group(1));
							circleCommand.setFill(filled);
							state=4;
							break;
						}
						error("Expected Circle filled");
						return false;

					case 4: // circle centre
						m = pCenter.matcher(l);
						if(m.matches()){
							int x = Integer.parseInt(m.group(1));
							int y = Integer.parseInt(m.group(2));
							circleCommand.setCentre(new Point(x, y));
							state=5;
							break;
						}
						error("Expected Circle center");
						return false;

					case 5: // circle radius
						m = pRadius.matcher(l);
						if(m.matches()){
							int rad = Integer.parseInt(m.group(1));
							if (rad < 0) {
								error("Expected Circle Radius");
								return false;
							}
							circleCommand.setRadius(rad);
							state=6;
							break;
						}
						error("Expected Circle Radius");
						return false;

					case 6: // end circle
						m = pCircleEnd.matcher(l);
						if(m.matches()){
							this.paintModel.addCommand(circleCommand);
							circleCommand = null;
							state=1;
							break;
						}
						error("Expected End Circle");
						return false;

					// Rectangle
					case 7: // rectangle colour
						m = pColor.matcher(l);
						if(m.matches()){
							int r = Integer.parseInt(m.group(1));
							int g = Integer.parseInt(m.group(2));
							int b = Integer.parseInt(m.group(3));
							if (r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255) {
								error("Expected Rectangle color");
								return false;
							}
							rectangleCommand.setColor(Color.rgb(r, g, b));
							state=8;
							break;
						}
						error("Expected Rectangle color");
						return false;

					case 8: // rectangle filled
						m = pfilled.matcher(l);
						if(m.matches()){
							boolean filled = Boolean.parseBoolean(m.group(1));
							rectangleCommand.setFill(filled);
							state=9;
							break;
						}
						error("Expected Rectangle filled");
						return false;

					case 9: // rectangle P1
						m = pP1.matcher(l);
						if(m.matches()){
							int x = Integer.parseInt(m.group(1));
							int y = Integer.parseInt(m.group(2));
							rectangleCommand.setP1(new Point(x, y));
							state = 10;
							break;
						}
						error("Expected Rectangle p1");
						return false;

					case 10: // rectangle P2
						m = pP2.matcher(l);
						if (m.matches()) {
							int x = Integer.parseInt(m.group(1));
							int y = Integer.parseInt(m.group(2));
							rectangleCommand.setP2(new Point(x, y));
							state = 11;
							break;
						}
						error("Expected Rectangle p2");
						return false;

					case 11: // end rectangle
						m = pRectangleEnd.matcher(l);
						if (m.matches()){
							this.paintModel.addCommand(rectangleCommand);
							rectangleCommand = null;
							state = 1;
							break;
						}
						error("Expected End Rectangle");
						return false;

					// Squiggle
					case 12: // squiggle color
						m = pColor.matcher(l);
						if(m.matches()){
							int r = Integer.parseInt(m.group(1));
							int g = Integer.parseInt(m.group(2));
							int b = Integer.parseInt(m.group(3));
							if (r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255) {
								error("Expected Squiggle color");
								return false;
							}
							squiggleCommand.setColor(Color.rgb(r, g, b));
							state=13;
							break;
						}
						error("Expected Squiggle color");
						return false;

					case 13: // squiggle filled
						m = pfilled.matcher(l);
						if(m.matches()){
							boolean filled = Boolean.parseBoolean(m.group(1));
							squiggleCommand.setFill(filled);
							state=14;
							break;
						}
						error("Expected Squiggle filled");
						return false;

					case 14: // squiggle points
						m = pPointsStart.matcher(l);
						if(m.matches()){
							state=15;
							break;
						}
						error("Expected Squiggle points");
						return false;

					case 15: // squiggle point or end points
						m = pPointsEnd.matcher(l);
						if(m.matches()){
							state=16;
							break;
						}
						m = pPoint.matcher(l);
						if (m.matches()) {
							int x = Integer.parseInt(m.group(1));
							int y = Integer.parseInt(m.group(2));
							squiggleCommand.add(new Point(x, y));
							break;
						}
						error("Expected Squiggle point or end points");
						return false;

					case 16: // end squiggle
						m = pSquiggleEnd.matcher(l);
						if(m.matches()){
							this.paintModel.addCommand(squiggleCommand);
							squiggleCommand = null;
							state = 1;
							break;
						}
						error("Expected End Squiggle");
						return false;

					// Polyline
					case 17: // polyline color
						m = pColor.matcher(l);
						if(m.matches()){
							int r = Integer.parseInt(m.group(1));
							int g = Integer.parseInt(m.group(2));
							int b = Integer.parseInt(m.group(3));
							if (r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255) {
								error("Expected Polyline color");
								return false;
							}
							polylineCommand.setColor(Color.rgb(r, g, b));
							state=18;
							break;
						}
						error("Expected Polyline color");
						return false;

					case 18: // polyline filled
						m = pfilled.matcher(l);
						if(m.matches()){
							boolean filled = Boolean.parseBoolean(m.group(1));
							polylineCommand.setFill(filled);
							state=19;
							break;
						}
						error("Expected Polyline filled");
						return false;

					case 19: // polyline points
						m = pPointsStart.matcher(l);
						if(m.matches()){
							state=20;
							break;
						}
						error("Expected Polyline points");
						return false;

					case 20: // polyline point or end points
						m = pPointsEnd.matcher(l);
						if(m.matches()){
							state=21;
							break;
						}
						m = pPoint.matcher(l);
						if (m.matches()) {
							int x = Integer.parseInt(m.group(1));
							int y = Integer.parseInt(m.group(2));
							polylineCommand.addPoint(new Point(x, y));
							break;
						}
						error("Expected Polyline point or end points");
						return false;

					case 21: // end polyline
						m = pPolylineEnd.matcher(l);
						if(m.matches()){
							this.paintModel.addCommand(polylineCommand);
							polylineCommand = null;
							state = 1;
							break;
						}
						error("Expected End Polyline");
						return false;

					case 22: // already saw EndPaintFileSaver
						if(!l.equals("")){
							error("Extra content after End of File");
							return false;
						}
						break;

					default:
						error("Unexpected end of file");
						return false;
				}
			}
			if (state != 22){
				error("Unexpected end of file");
				return false;
			}
		}
		catch (Exception e){
			error("Unexpected end of file");
			return false;
		}
		return true;
					/**
					 * I have around 20+/-5 cases in my FSM. If you have too many
					 * more or less, you are doing something wrong. Too few, and I bet I can find
					 * a bad file that you will say is good. Too many and you are not capturing the right concepts.
					 *
					 * Here are the errors I catch. All of these should be in your code.
					 *
					 error("Expected Start of Paint Save File");
					 error("Expected Start of Shape or End Paint Save File");
					 error("Expected Circle color");
					 error("Expected Circle filled");
					 error("Expected Circle center");
					 error("Expected Circle Radius");
					 error("Expected End Circle");
					 error("Expected Rectangle color");
					 error("Expected Rectangle filled");
					 error("Expected Rectangle p1");
					 error("Expected Rectangle p2");
					 error("Expected End Rectangle");
					 error("Expected Squiggle color");
					 error("Expected Squiggle filled");
					 error("Expected Squiggle points");
					 error("Expected Squiggle point or end points");
					 error("Expected End Squiggle");
					 error("Expected Polyline color");
					 error("Expected Polyline filled");
					 error("Expected Polyline points");
					 error("Expected Polyline point or end points");
					 error("Expected End Polyline");
					 error("Extra content after End of File");
					 error("Unexpected end of file");
					 */
	}
}
