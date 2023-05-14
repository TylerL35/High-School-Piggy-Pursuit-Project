package core;

import piggy.client.PiggyClient;
import processing.core.PApplet;

/**
 * This class contains the main method.
 * 
 * @author Shelby (thanks for the example)
 *
 */
public class Main {

	public static void main(String args[]) throws Exception {
		System.out.println("Starting piggy client");
		PiggyClient piggyClient = new PiggyClient("127.0.0.1");
		new Thread(piggyClient).start();
		// Ask server what role am I playing in this game.
		piggyClient.getPlayerRoleFromServer();
		System.out.println("Piggy client actor request sent");
		DrawingSurface drawing = new DrawingSurface();
		PApplet.runSketch(new String[] { "" }, drawing);
		drawing.windowResizable(false);
	}

}
