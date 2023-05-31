package piggy.client;

import java.awt.Point;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.util.ArrayList;

import data.Actor;
import data.ActorReadyResponse;
import data.ActorRequest;
import data.ActorResponse;
import data.AddPlayerRequest;
import data.Data;
import data.Image;
import data.KeyPressedRequest;
import data.KeyReleasedRequest;
import data.UpdateCountdownResponse;
import data.UpdateObstacleResponse;
import data.UpdatePlayerResponse;
import data.WinResponse;
import processing.core.PApplet;
import processing.sound.SoundFile;
import screens.MapScreen;
import screens.MenuScreen;
import screens.Screen;
import screens.ScreenSwitcher;
import sprites.Farmer;
import sprites.Obstacle;
import sprites.Piggy;
import sprites.Player;

/**
 * Suspect that the slow response in the lab computer is caused by the overhead
 * in calling the draw() function. Reduced the frequency of calling the draw
 * function from 60 frames per second to 30 to see if it improves the response.
 * In home computer, it used slightly over 20% of GPU (graphics processor) per
 * piggy client at peak, and less than 320MB of memory. So memory is unlikely
 * the issue. When running the program, can open "Task Manager" and under Apps
 * find the Java(TM) Platform SE binary > PiggyClient and inspect the
 * CPU/Memory/GPU usage stats to troubleshoot further.
 */
public class PiggyClient extends PApplet implements ScreenSwitcher, Runnable {

	private final Socket socket;
	private final ObjectOutputStream output;
	private Actor actor = Actor.UNKNOWN;
	private boolean isAppletSetupCalled = false;

	private int playerID;
	private ArrayList<Player> players;
	private ArrayList<Obstacle> obstacles;

	private float ratioX, ratioY;

	private Screen activeScreen;
	private ArrayList<Screen> screens;

	private Piggy piggyPlayer;
	private Farmer farmerPlayer;

	public static SoundFile s;
	
	private int countdown;

	private boolean gameReady;
	
	private boolean gameOver;
	
	private boolean winner;

	public PiggyClient(String serverAddress, int serverPort) throws Exception {
		socket = new Socket(serverAddress, serverPort);
		socket.setKeepAlive(true);
		output = new ObjectOutputStream(socket.getOutputStream());
		this.players = new ArrayList<Player>();
		this.obstacles = new ArrayList<Obstacle>();
		gameReady = false;
		countdown = 120 * 60;
		gameOver = false;
		winner = false;
	}

	@Override
	public void settings() {
		super.setSize(800, 800);
	}

	// Listening to data sent from the server
	@Override
	public void run() {

		try {
			ObjectInputStream input = new ObjectInputStream(socket.getInputStream());

			while (true) {
				Object message = input.readUnshared();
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
										while (!gameReady) {
											Thread.sleep(200);
											if (gameReady) {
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
										}

									}
								} catch (InterruptedException e) {
									// continue;
								}
							}
						}
					}).start();
				} else if (message instanceof ActorReadyResponse) {
					System.out.println("Recieved ready response");
					this.gameReady = true;
					this.switchScreen(ScreenSwitcher.GAME_SCREEN);
				} else if (message instanceof UpdateCountdownResponse) {
					handleCountdownResponse((UpdateCountdownResponse) message);
				} else if (message instanceof WinResponse) { 
					handleWinResponse((WinResponse) message);
				}
				else if (message instanceof Data) {
					Data receivedData = (Data) message;
					switch (receivedData.type()) {
					case UPDATE_PLAYER_RESPONSE: {
						UpdatePlayerResponse updatePlayerResponse = ((UpdatePlayerResponse) receivedData.data());
						this.players = updatePlayerResponse.players();
					}
						break;
					case UPDATE_OBSTACLE_RESPONSE: {
						UpdateObstacleResponse updateObstacleResponse = ((UpdateObstacleResponse) receivedData.data());
						this.obstacles = updateObstacleResponse.obstacles();
					}
						break;
					default:
						throw new RuntimeException("Invalid data type received: " + receivedData.type());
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
	 * initializes fields related to draw method in each screen
	 */
	@Override
	public void setup() {
		System.out.println("PiggyClient.setup ...");

		// Tried to reduce the drawing frequency, that is
		// how many times the draw function will be called per second,
		// to minimize the drawing overhead.
		delay(30); // sleep for 30 milliseconds in between draw().
		frameRate(30.0f); // call draw() 30 times per second (default=60)

		s = new SoundFile(this, "sounds/Forget the Whale - Vampires of South Dakota (Instrumental).mp3");
		s.loop();
		screens = new ArrayList<Screen>();

		Image.loadImages(this);
		piggyPlayer = new Piggy(this.playerID, 100.0, 50.0);
		farmerPlayer = new Farmer(this.playerID, 700.0, 550.0);

		isAppletSetupCalled = true;
		System.out.println("PiggyClient.setup isAppletSetupCalled = true");

		MenuScreen screen1 = new MenuScreen(this);
		screens.add(screen1);

		MapScreen screen2 = new MapScreen(this);
		screens.add(screen2);

		activeScreen = screens.get(0);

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

		activeScreen.draw();

		pop();
	}

	/**
	 * method for when key is pressed
	 */
	@Override
	public void keyPressed() {
		if (key == ESC) // This prevents a processing program from closing on escape key
			this.switchScreen(ScreenSwitcher.MENU_SCREEN);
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
		return this.players;
	}

	public int getPlayerID() {
		return this.playerID;
	}

	public ArrayList<Obstacle> getObstacles() {
		return this.obstacles;
	}
	
	public int getCountdown() {
		return this.countdown;
	}
	
	private synchronized void handleCountdownResponse(UpdateCountdownResponse request) throws IOException {
		this.countdown = request.countdown();
	}
	
	private void handleWinResponse(WinResponse request) throws IOException {
		String w = request.winner();
		if (w.equals("piggy") && players.get(playerID) instanceof Piggy) {
			winner = true;
		} else if (w.equals("farmer") && players.get(playerID) instanceof Farmer) {
			winner = true;
		} else {
			winner = false;
		}
		gameOver = true;
	}
	
	public boolean getGameStatus() {
		return this.gameOver;
	}
	
	public boolean getWinner() {
		return this.winner;
	}

}
