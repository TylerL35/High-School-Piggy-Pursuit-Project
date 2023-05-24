package screens;



import java.awt.Point;
import java.awt.Rectangle;

import piggy.client.PiggyClient;

/**
 * This class is the main menu at the start of the game, displaying options to host or join a lobby. 
 * 
 * @author Larry
 */
public class MenuScreen extends Screen {
	
	private Rectangle button;

	/**
	 * Creates a new MenuScreen with default width and height
	 * 
	 * @param surface DrawingSurface to draw the screen on
	 */
	public MenuScreen(PiggyClient surface) {
		super(surface, surface.displayWidth, surface.displayHeight);

		button = new Rectangle(800/2-100,600/2-50,200,100);
	}


	/**
	 * Draws the MenuScreen on the DrawingSurface field surface
	 */
	public void draw() {
		
		PiggyClient surface = getSurface();

		surface.background(255,255,255);
		
		surface.rect(button.x, button.y, button.width, button.height, 10, 10, 10, 10);
		surface.fill(0);
		String str = "Click me!";
		float w = getSurface().textWidth(str);
		surface.text(str, button.x+button.width/2-w/2, button.y+button.height/2);
		
	}

	/**
	 * Event handler for mouse pressed
	 */
	public void mousePressed() {
		PiggyClient surface = getSurface();
		Point p = surface.actualCoordinatesToAssumed(new Point(surface.mouseX,surface.mouseY));
		if (button.contains(p))
			surface.switchScreen(ScreenSwitcher.GAME_SCREEN);
	}
	

}

