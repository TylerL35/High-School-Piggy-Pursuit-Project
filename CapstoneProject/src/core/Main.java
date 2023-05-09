package core;

import processing.core.PApplet;


/**
 * This class is used to start the program. 
 * @author Shelby (thanks for the example)
 *
 */
public class Main {

	public static void main(String args[]) {
		DrawingSurface drawing = new DrawingSurface();
		PApplet.runSketch(new String[]{""}, drawing);
		drawing.windowResizable(true);
	}
	
}
