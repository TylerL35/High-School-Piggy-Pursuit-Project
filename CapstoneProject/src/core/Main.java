package core;

import processing.core.PApplet;


/**
 * This class contains the main method. 
 * @author Shelby (thanks for the example)
 *
 */
public class Main {

	public static void main(String args[]) {
		DrawingSurface drawing = new DrawingSurface();
		PApplet.runSketch(new String[]{""}, drawing);
		drawing.windowResizable(false);
	}
	
}
