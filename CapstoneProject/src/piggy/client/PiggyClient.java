package piggy.client;

import static data.Constant.SERVER_PORT;

import java.awt.Point;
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
import data.Image;
import data.KeyPressedRequest;
import data.KeyReleasedRequest;
import data.UpdatePlayerResponse;
import processing.core.PApplet;
import screens.MapScreen;
import screens.MenuScreen;
import screens.Screen;
import screens.ScreenSwitcher;
import sprites.Farmer;
import sprites.Piggy;
import sprites.Player;

public class PiggyClient extends PApplet implements ScreenSwitcher, Runnable {

	private final Socket socket;
	private final ObjectOutputStream output;
	private Actor actor = Actor.UNKNOWN;
	private boolean isAppletSetupCalled = false;

	private int playerID;
	private ArrayList<Player> players;

	public float ratioX, ratioY;

	private Screen activeScreen;
	private ArrayList<Screen> screens;

	private Piggy piggyPlayer;
	private Farmer farmerPlayer;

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
						System.out.println("Wait until piggy client's setup() is called to send Add Piggy Request");
					} else if (actor == Actor.FARMER) {
						System.out.println("Wait until piggy client's setup() is called to send Add Farmer Request");
					}
					new Thread(new Runnable() {
						@Override
						public void run() {
							while (!isAppletSetupCalled) {
								try {
									Thread.sleep(200);
									if (isAppletSetupCalled) {
										try {
											if (actor == Actor.PIGGY) {
												System.out.println("Sending Add Piggy Request");
												send(new AddPlayerRequest("127.0.0.1", piggyPlayer));
											} else if (actor == Actor.FARMER) {
												System.out.println("Sending Add Farmer Request");
												send(new AddPlayerRequest("127.0.0.1", farmerPlayer));
											}
										} catch (IOException ioe) {
											throw new RuntimeException(ioe);
										}
									}
								} catch (InterruptedException e) {
									// continue;
								}
							}
						}
					}).start();
				} else if (message instanceof UpdatePlayerResponse) {
					System.out.println("Server updated players");
					System.out.println(((UpdatePlayerResponse) message).players().size());
					UpdatePlayerResponse updatePlayerResponse = ((UpdatePlayerResponse) message);
					System.out.println("UpdatePlayerResponse = " + updatePlayerResponse);
					synchronized (this) {
						System.out.println("before players update players = " + this.players);
						this.players = updatePlayerResponse.players();
						System.out.println("after players update players = " + this.players);
					}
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
	@Override
	public void settings() {
		size(800, 600);
	}

	/**
	 * initializes fields related to draw method in each screen
	 */
	@Override
	public void setup() {
		System.out.println("PiggyClient.setup ...");
		screens = new ArrayList<Screen>();

		Image.loadImages(this);
		piggyPlayer = new Piggy(this.playerID, 100.0, 50.0);
		farmerPlayer = new Farmer(this.playerID, 100.0, 50.0);

		isAppletSetupCalled = true;
		System.out.println("PiggyClient.setup isAppletSetupCalled = true");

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
	@Override
	public void draw() {
		ratioX = (float) width / activeScreen.DRAWING_WIDTH;
		ratioY = (float) height / activeScreen.DRAWING_HEIGHT;

		push();

		scale(ratioX, ratioY);
//
////		if (this.isPressed(KeyEvent.VK_ESCAPE)) {
////			this.switchScreen(ScreenSwitcher.MENU_SCREEN);
////			return;
////		}
////		if (this.isPressed(KeyEvent.VK_A))
////			players.get(playerID).walk(Player.LEFT);
////		if (this.isPressed(KeyEvent.VK_D))
////			players.get(playerID).walk(Player.RIGHT);
////		if (this.isPressed(KeyEvent.VK_W))
////			players.get(playerID).walk(Player.UP);
////		if (this.isPressed(KeyEvent.VK_S))
////			players.get(playerID).walk(Player.DOWN);
////		if (this.isPressed(49)) {
////			if (players.get(playerID).getCD(1) == 0)
////				players.get(playerID).ability1();
////		}
////		if (this.isPressed(50)) {
////			if (players.get(playerID).getCD(2) == 0)
////				players.get(playerID).ability2();
////		}
////		if (this.isPressed(51)) {
////			if (players.get(playerID).getCD(3) == 0)
////				players.get(playerID).ability3();
////		}
////		if (this.isPressed(32)) {
////			players.get(playerID).dealDamage(1);
////		}

		activeScreen.draw();

		pop();
	}

	/**
	 * method for when key is pressed
	 */
	@Override
	public void keyPressed() {
		if (key == ESC) // This prevents a processing program from closing on escape key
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
	@Override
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
	@Override
	public void mousePressed() {
		activeScreen.mousePressed();
	}

	/**
	 * run when mouse is moved
	 */
	@Override
	public void mouseMoved() {
		activeScreen.mouseMoved();
	}

	/**
	 * run when mouse is dragged
	 */
	@Override
	public void mouseDragged() {
		activeScreen.mouseDragged();
	}

	/**
	 * run when mouse is released
	 */
	@Override
	public void mouseReleased() {
		activeScreen.mouseReleased();
	}

	public Point assumedCoordinatesToActual(Point assumed) {
		return new Point((int) (assumed.getX() * ratioX), (int) (assumed.getY() * ratioY));
	}

	public Point actualCoordinatesToAssumed(Point actual) {
		return new Point((int) (actual.getX() / ratioX), (int) (actual.getY() / ratioY));
	}

	@Override
	public void switchScreen(int i) {
		activeScreen = screens.get(i);
	}

	public synchronized ArrayList<Player> getPlayers() {
		System.out.println("players = " + this.players);
		return this.players;
	}

}
