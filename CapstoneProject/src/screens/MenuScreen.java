package screens;



import java.awt.Point;
import java.awt.Rectangle;
import java.io.IOException;

import javax.swing.JTextField;

import data.ActorReadyRequest;
import g4p_controls.GTextField;
import piggy.client.PiggyClient;
import processing.core.PImage;

/**
 * This class is the main menu at the start of the game, displaying options to host or join a lobby. 
 * 
 * @author Larry
 */
public class MenuScreen extends Screen {
	
	private String hostname;
	private Rectangle button, xButton;
	private PImage join, title, x;
	private GTextField t;
	/**
	 * Creates a new MenuScreen with default width and height
	 * 
	 * @param surface DrawingSurface to draw the screen on
	 */
	public MenuScreen(PiggyClient surface) {
		super(surface, 800, 800);
		join = surface.loadImage("img/JOIN.png");
		title = surface.loadImage("img/TITLEFINAL.png");
		x = surface.loadImage("img/X.png");
		button = new Rectangle(800/2-108,600/2-85/2, 216, 85);
		xButton = new Rectangle(0, 0, 117, 117);
		hostname = "127.0.0.1";

		t = new GTextField(surface, 250, 600, 300, 20);
		t.setText("ENTER IP (Larry use dispose() to get this to go away)");
	}


	/**
	 * Draws the MenuScreen on the DrawingSurface field surface
	 */
	public void draw() {
		
		PiggyClient surface = getSurface();

		surface.background(255,192,203);
		surface.push();
		surface.fill(0);
		String str = "Click me!";
		float w = getSurface().textWidth(str);
		surface.text(str, button.x+button.width/2-w/2, button.y+button.height/2);
		surface.imageMode(surface.CENTER);
		surface.image(join, 400, 300);
		surface.image(title, 400, 175);
		surface.image(x, 117/2, 117/2);
		t.draw();
		surface.pop();
	}

	/**
	 * Event handler for mouse pressed
	 */
	public void mousePressed() {
		PiggyClient surface = getSurface();
		Point p = surface.actualCoordinatesToAssumed(new Point(surface.mouseX,surface.mouseY));
		if (button.contains(p)) {
			try {
				surface.send(new ActorReadyRequest(hostname, surface.getPlayerID()));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
//			surface.switchScreen(ScreenSwitcher.GAME_SCREEN);
		} else if (xButton.contains(p)) {
			System.out.println("quit");
		}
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

