package screens;

import java.awt.Rectangle;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import data.MouseMovedRequest;
import piggy.client.PiggyClient;
import processing.core.PImage;
import sprites.Farmer;
import sprites.Obstacle;
import sprites.Piggy;
import sprites.Player;
import sprites.Sprite;

/**
 * The MapScreen class represents the primary game window of the program. It
 * contains the players, obstacles, and other entities of the game.
 * 
 * @author Larry (Lead)
 */
public class MapScreen extends Screen {
	
	private String hostname;
	private int countdown;
	private Rectangle screenRect;
	private PImage victory;
	private PImage defeat;
	private int winLose;

	/**
	 * Creates a new MapScreen with default width and height
	 * 
	 * @param surface PiggyClient to draw the screen on
	 */
	public MapScreen(PiggyClient surface) {
		super(surface, 800, 800);
		screenRect = new Rectangle(0, 0, DRAWING_WIDTH, DRAWING_HEIGHT);
		countdown = 120 * 60;
		hostname = "127.0.0.1";
		victory = surface.loadImage("img/WINNER.png");
		defeat = surface.loadImage("img/DEFEAT.png");
		winLose = 0;
	
	}

	// The statements in the setup() function
	// execute once when the program begins
	/**
	 * Executed once the program begins, initializes all the fields related to the
	 * draw method
	 */
	@Override
	public void setup() {
		PiggyClient surface = getSurface();
		// piggy = new Piggy(surface.loadImage("img/SURPRISEPIGGY.png"),
		// surface.loadImage("img/TRANSPARENT.png"), 100,50);
	}

	/**
	 * Draws the MapScreen on the PiggyClient field surface
	 */
	@Override
	public void draw() {

		PiggyClient surface = getSurface();

		// drawing stuff

		surface.background(154,205,50);
		
		for (Obstacle s : surface.getObstacles()) {
			s.draw(surface);
		}

		for (Player player : surface.getPlayers()) {
//			player.interactWithObstacles(obstacles);
			player.draw(surface);
		}
		
		int seconds = countdown / 60;
		surface.text(seconds/60 + ": " + ((seconds%60>9) ? seconds%60 : "0" + seconds%60), 380, 20);
		countdown--;
		
		if (winLose == 1)
			surface.image(victory, 0, 0);
		if (winLose == 2)
			surface.image(defeat, 0, 0);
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

		// if (!screenRect.intersects(piggy))
		// piggy = new Piggy(surface.loadImage("img/SURPRISEPIGGY.png"),
		// surface.loadImage("img/TRANSPARENT.png"), 100,
		// 50);

	}

	public void setWin(Boolean didWin)
	{
		if (didWin)
		{
			winLose = 1;
		}
		else 
			winLose = 2;
	}
	/**
	 * Event handler for mouse moved
	 */
	@Override
	public void mouseMoved() {
		PiggyClient surface = getSurface();

		double scaleX = surface.mouseX * DRAWING_WIDTH / surface.width;
		double scaleY = surface.mouseY * DRAWING_HEIGHT / surface.height;
		
		try {
			surface.send(new MouseMovedRequest(hostname, Double.valueOf(scaleX), Double.valueOf(scaleY)));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//piggy.turnToward(scaleX, scaleY);
	}

}