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
 * The MapScreen class represents the primary game window of the program - it
 * displays the game map, including players, obstacles, and other entities.
 * 
 * @author Larry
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
			
			surface.fill(100);
			s.draw(surface);
		}

		for (Player player : surface.getPlayers()) {
			player.draw(surface);
		}
		
		if (surface.getPlayers().size() > 1) {
			surface.getPlayers().get(surface.getPlayerID()).drawCooldown(surface);
		}
		
		int seconds = surface.getCountdown() / 60;
		surface.text(seconds/60 + ": " + ((seconds%60>9) ? seconds%60 : "0" + seconds%60), 380, 20);
		countdown--;
		
		if (surface.getGameStatus()) {
			if (surface.getWinner()) {
				surface.image(victory, 0, 0);
			} else {
				surface.image(defeat, 0, 0);
			}
		}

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
	}

}