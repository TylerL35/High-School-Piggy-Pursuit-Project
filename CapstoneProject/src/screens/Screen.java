package screens;

import core.DrawingSurface;
import processing.core.PApplet;

/**
 * A superclass that contains the common methods for a screen. A screen is used to draw the graphic part of the program.
 * 
 * @author larry
 */
public abstract class Screen {

	private DrawingSurface surface;
	
	public final int DRAWING_WIDTH, DRAWING_HEIGHT;
	
	/**
	 * Creates a new screen with integer width and height
	 * 
	 * @param surface DrawingSurface to draw the screen on
	 * @param width width of the screen
	 * @param height height of the screen
	 */
	public Screen(DrawingSurface surface, int width, int height) {
		this.surface = surface;
		this.DRAWING_WIDTH = width;
		this.DRAWING_HEIGHT = height;
	}
	
	/**
	 * Executed once the program begins, initializes all the fields related to the draw method
	 */
	public void setup() {
		
	}
	
	/**
	 * Draws the screen on a PApplet
	 * 
	 * @param drawer PApplet to draw on
	 */
	public void draw(PApplet drawer) {
		
	}
	
	/**
	 * Event handler for mouse pressed
	 */
	public void mousePressed() {
		
	}
	
	/**
	 * Event handler for mouse moved
	 */
	public void mouseMoved() {
		
	}
	
	/**
	 * Event handler for mouse dragged
	 */
	public void mouseDragged() {
		
	}
	
	/**
	 * Event handler for mouse released
	 */
	public void mouseReleased() {
		
	}
	
	/**
	 * Returns the DrawingSurface to draw the screen on
	 * 
	 * @return the DrawingSurface to draw the screen on
	 */
	public DrawingSurface getSurface() {
		return this.surface;
	}
	
}
