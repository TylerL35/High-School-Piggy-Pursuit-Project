package screens;


import java.awt.Rectangle;
import java.awt.Shape;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

import piggy.client.PiggyClient;
import sprites.Farmer;
import sprites.Obstacle;
import sprites.Piggy;
import sprites.Player;
import sprites.Sprite;

/**
 * The MapScreen class represents the primary game window of the program. It contains the players, obstacles, and other entities of the game. 
 * 
 * @author Larry (Lead)
 */
public class MapScreen extends Screen {
	
	private Rectangle screenRect;

	private Piggy piggy;
	private Farmer farmer;
	private List<Obstacle> obstacles;

	/**
	 * Creates a new MapScreen with default width and height
	 * 
	 * @param surface PiggyClient to draw the screen on
	 */
	public MapScreen(PiggyClient surface) {
		super(surface, 800, 600);
		screenRect = new Rectangle(0,0,DRAWING_WIDTH,DRAWING_HEIGHT);
		obstacles = new ArrayList<Obstacle>();

		obstacles.add(new Obstacle(0,250,100,50));
		obstacles.add(new Obstacle(700,250,100,50));
		obstacles.add(new Obstacle(200,400,400,50));
		obstacles.add(new Obstacle(375,300,50,100));
		obstacles.add(new Obstacle(300,250,200,50));
	}
	
	// The statements in the setup() function 
	// execute once when the program begins
	/**
	 * Executed once the program begins, initializes all the fields related to the draw method
	 */
	public void setup() {
		PiggyClient surface = getSurface();
		piggy = new Piggy(surface.loadImage("img/SURPRISEPIGGY.png"), surface.loadImage("img/TRANSPARENT.png"), 100,50);
	}
	

	/**
	 * Draws the MapScreen on the PiggyClient field surface
	 */
	public void draw() {
		
		PiggyClient surface = getSurface();
		
		// drawing stuff
		
		surface.background(0,255,255);   

		for (Sprite s : obstacles) {
			s.draw(surface);
		}

		for (int i = 0; i < surface.getPlayers().size(); i++) {
			System.out.println("Attempting to draw");
			surface.getPlayers().get(i).draw(surface);
		}
		
		// modifying stuff

//		if (surface.isPressed(KeyEvent.VK_ESCAPE)) {
//			surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
//			return;
//		}
//		if (surface.isPressed(KeyEvent.VK_A))
//			piggy.walk(Player.LEFT);
//		if (surface.isPressed(KeyEvent.VK_D))
//			piggy.walk(Player.RIGHT);
//		if (surface.isPressed(KeyEvent.VK_W))
//			piggy.walk(Player.UP);
//		if (surface.isPressed(KeyEvent.VK_S))
//			piggy.walk(Player.DOWN);
//		if (surface.isPressed(49)) {
//			if (piggy.getCD(1) == 0)
//				piggy.ability1();
//		}
//		if (surface.isPressed(50)) {
//			if (piggy.getCD(2) == 0)
//				piggy.ability2();
//		}
//		if (surface.isPressed(51)) {
//			if (piggy.getCD(3) == 0)
//				piggy.ability3();
//		}
//		if (surface.isPressed(32)) {
//			piggy.dealDamage(1);
//		}

		piggy.act(obstacles);

		if (!screenRect.intersects(piggy))
			piggy = new Piggy(surface.loadImage("img/SURPRISEPIGGY.png"), surface.loadImage("img/TRANSPARENT.png"), 100,50);

	}

	/**
	 * Event handler for mouse moved
	 */
	public void mouseMoved()
	{
		PiggyClient surface = getSurface();
		
		double scaleX = surface.mouseX*DRAWING_WIDTH/surface.width;
		double scaleY = surface.mouseY*DRAWING_HEIGHT/surface.height;
		piggy.turnToward(scaleX, scaleY);
	}
	
}