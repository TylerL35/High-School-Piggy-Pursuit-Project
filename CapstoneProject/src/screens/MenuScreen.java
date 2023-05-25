package screens;



import java.awt.Point;
import java.awt.Rectangle;

import piggy.client.PiggyClient;
import processing.core.PImage;

/**
 * This class is the main menu at the start of the game, displaying options to host or join a lobby. 
 * 
 * @author Larry
 */
public class MenuScreen extends Screen {
	
	private Rectangle button;
	private PImage join, title;
	/**
	 * Creates a new MenuScreen with default width and height
	 * 
	 * @param surface DrawingSurface to draw the screen on
	 */
	public MenuScreen(PiggyClient surface) {
		super(surface, 800, 600);
		join = surface.loadImage("img/JOIN.png");
		title = surface.loadImage("img/TITLEFINAL.png");
		button = new Rectangle(800/2-108,600/2-85/2, 216, 85);
	}


	/**
	 * Draws the MenuScreen on the DrawingSurface field surface
	 */
	public void draw() {
		
		PiggyClient surface = getSurface();

		surface.background(255,192,203);
		surface.push();
		surface.rect(button.x, button.y, button.width, button.height, 10, 10, 10, 10);
		surface.fill(0);
		String str = "Click me!";
		float w = getSurface().textWidth(str);
		surface.text(str, button.x+button.width/2-w/2, button.y+button.height/2);
		surface.imageMode(surface.CENTER);
		surface.image(join, 400, 300);
		surface.image(title, 400, 100);
		surface.pop();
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
	
	public void mouseMoved()
	{
		PiggyClient surface = getSurface();
		Point p = surface.actualCoordinatesToAssumed(new Point(surface.mouseX,surface.mouseY));
		if (button.contains(p))
			join.resize((int) (224 * 2), (int) ( 91 * 2));
		else
			join.resize(224, 91);
	}
}

