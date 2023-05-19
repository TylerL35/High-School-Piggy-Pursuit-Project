package piggy.client;

import static data.Constant.SERVER_PORT;

import java.awt.Point;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.util.ArrayList;

import data.Actor;
import data.ActorRequest;
import data.ActorResponse;
import data.AddPlayerRequest;
import data.KeyPressedRequest;
import data.KeyReleasedRequest;
import data.UpdatePlayerResponse;
import processing.core.PApplet;
import screens.MapScreen;
import screens.MenuScreen;
import screens.Screen;
import screens.ScreenSwitcher;
import sprites.Piggy;
import sprites.Player;

public class PiggyClient extends PApplet implements ScreenSwitcher, Runnable {

	private final Socket socket;
	private final ObjectOutputStream output;
	private Actor actor = Actor.UNKNOWN;

	private int playerID;
	private ArrayList<Player> players;

	public float ratioX, ratioY;

	private Screen activeScreen;
	private ArrayList<Screen> screens;

	public PiggyClient(String hostname) throws Exception {
		socket = new Socket(hostname, SERVER_PORT);
		socket.setKeepAlive(true);
		output = new ObjectOutputStream(socket.getOutputStream());
		this.players = new ArrayList<Player>();
	}

	// Listening to data sent from the server
	@Override
	public void run() {

		try {
			ObjectInputStream input = new ObjectInputStream(socket.getInputStream());

			while (true) {
				Object message = input.readObject();
				if (message instanceof ActorResponse) {
					this.actor = ((ActorResponse) message).actor();
					this.playerID = ((ActorResponse) message).playerID();
					System.out.println("Server assigned role " + actor + " to me, player id" + playerID);
					if (actor == Actor.PIGGY) {
						send(new AddPlayerRequest("127.0.0.1", new Piggy(this.loadImage("img/SURPRISEPIGGY.png"), this.loadImage("img/TRANSPARENT.png"), 100,50), playerID));
					} else if (actor == Actor.FARMER) {
						send(new AddPlayerRequest("127.0.0.1", new Piggy(this.loadImage("img/SURPRISEPIGGY.png"), this.loadImage("img/TRANSPARENT.png"), 100,50), playerID));
					}
				} else if (message instanceof UpdatePlayerResponse) {
					this.players = ((UpdatePlayerResponse) message).players();
				}
			}
		} catch (ClassNotFoundException | IOException e) {
			e.printStackTrace();
		}


	}

	// Send actions back to the server.
	public void send(Serializable message) throws IOException {
		output.writeObject(message);
	}

	public boolean isActorReady() {
		return actor != Actor.UNKNOWN;
	}

	public void getPlayerRoleFromServer() throws IOException {
		if (isActorReady()) {
			// Skip if already received an assignment from the server.
		}
		send(new ActorRequest("127.0.0.1"));
	}


	/**
	 * sets window size
	 */
	public void settings() {
		size(800, 600);

	}

	/**
	 * initializes fields related to draw method in each screen
	 */
	public void setup() {

		screens = new ArrayList<Screen>();


		MenuScreen screen1 = new MenuScreen(this);
		screens.add(screen1);

		MapScreen screen2 = new MapScreen(this);
		screens.add(screen2);

		activeScreen = screens.get(1);

		for (Screen s : screens)
			s.setup();
	}

	/**
	 * draw method constantly being run by processing
	 */
	public void draw() {
		ratioX = (float)width/activeScreen.DRAWING_WIDTH;
		ratioY = (float)height/activeScreen.DRAWING_HEIGHT;

		push();

		scale(ratioX, ratioY);

		if (surface.isPressed(KeyEvent.VK_ESCAPE)) {
			surface.switchScreen(ScreenSwitcher.MENU_SCREEN);
			return;
		}
		if (surface.isPressed(KeyEvent.VK_A))
			piggy.walk(Player.LEFT);
		if (surface.isPressed(KeyEvent.VK_D))
			piggy.walk(Player.RIGHT);
		if (surface.isPressed(KeyEvent.VK_W))
			piggy.walk(Player.UP);
		if (surface.isPressed(KeyEvent.VK_S))
			piggy.walk(Player.DOWN);
		if (surface.isPressed(49)) {
			if (piggy.getCD(1) == 0)
				piggy.ability1();
		}
		if (surface.isPressed(50)) {
			if (piggy.getCD(2) == 0)
				piggy.ability2();
		}
		if (surface.isPressed(51)) {
			if (piggy.getCD(3) == 0)
				piggy.ability3();
		}
		if (surface.isPressed(32)) {
			piggy.dealDamage(1);
		}


		activeScreen.draw();

		pop();
	}

	/**
	 * method for when key is pressed
	 */
	public void keyPressed() {
		if (key == ESC)  // This prevents a processing program from closing on escape key
			key = 0;
		try {
			send(new KeyPressedRequest("127.0.0.1", keyCode, playerID));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	/**
	 * method for when key is released
	 */
	public void keyReleased() {
		try {
			send(new KeyReleasedRequest("127.0.0.1", Integer.valueOf(keyCode), playerID));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}


	/**
	 * run when mouse is pressed
	 */
	public void mousePressed() {
		activeScreen.mousePressed();
	}

	/**
	 * run when mouse is moved
	 */
	public void mouseMoved() {
		activeScreen.mouseMoved();
	}

	/**
	 * run when mouse is dragged
	 */
	public void mouseDragged() {
		activeScreen.mouseDragged();
	}

	/**
	 * run when mouse is released
	 */
	public void mouseReleased() {
		activeScreen.mouseReleased();
	}

	public Point assumedCoordinatesToActual(Point assumed) {
		return new Point((int)(assumed.getX()*ratioX), (int)(assumed.getY()*ratioY));
	}

	public Point actualCoordinatesToAssumed(Point actual) {
		return new Point((int)(actual.getX()/ratioX) , (int)(actual.getY()/ratioY));
	}

	@Override
	public void switchScreen(int i) {
		activeScreen = screens.get(i);
	}

}
