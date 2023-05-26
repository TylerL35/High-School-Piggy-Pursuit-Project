/**
 * 
 */
package piggy.server;

import static data.Constant.SERVER_PORT;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

import data.Actor;
import data.AddPlayerRequest;
import data.Data;
import data.DataType;
import data.ReadyResponse;
import data.UpdateObstacleResponse;
import data.UpdatePlayerResponse;
import sprites.Obstacle;
import sprites.Player;

/**
 * Piggy game server, receives actions from the Piggy clients, and pushes Piggy
 * state updates to the clients.
 *
 */
public class PiggyServer {

	private static ServerSocket serverSocket = null;
	private static List<Actor> playerRoles = new ArrayList<>();
	private static ArrayList<Player> players = new ArrayList<Player>();
	private static ArrayList<PiggyConnection> connections = new ArrayList<PiggyConnection>();
	private static ArrayList<Obstacle> obstacles = new ArrayList<Obstacle>();
	
	private static boolean player1Ready;
	private static boolean player2Ready;
	
	private static int MAX_PLAYERS = 2;

	public static void main(String[] args) throws IOException {
		playerRoles.add(Actor.FARMER);
		playerRoles.add(Actor.PIGGY);
		obstacles.add(new Obstacle(0, 400, 100, 200));
		obstacles.add(new Obstacle(700, 250, 100, 200));
		obstacles.add(new Obstacle(375, 300, 50, 100));
		obstacles.add(new Obstacle(300, 250, 200, 50));
		obstacles.add(new Obstacle(100, 0, 200, 50));
		obstacles.add(new Obstacle(300, 600, 200, 20));
		obstacles.add(new Obstacle(600, 600, 50, 50));

		Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
			@Override
			public void run() {
				shutDown();
			}
		}));
		
		new Thread(new Runnable() {
			@Override
			public void run() {
				while (!isReady(0) || !isReady(1)) {
					try {
						Thread.sleep(200);
						if (isReady(0) && isReady(1)) {
							System.out.println("BOTH ARE READY");
							try {
								for (PiggyConnection c : connections) {
									System.out.println("Sending Ready Request");
									c.send(new ReadyResponse("127.0.0.1"));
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

		try {
			serverSocket = new ServerSocket(SERVER_PORT);
			System.out.println("Piggy server listening on port " + SERVER_PORT);

			while (true) {
				Socket socket = serverSocket.accept();
				System.out.println("Connected from a client");
				Actor role = playerRoles.isEmpty() ? Actor.UNKNOWN : playerRoles.remove(0);
				if (connections.size() < 3) {
					PiggyConnection c = new PiggyConnection(role, connections.size(), socket);
					new Thread(c).start();
					connections.add(c);
				}
				updateObstacles();
			}
		} catch (Exception e) {
			shutDown();
		}
	}

	public static synchronized void shutDown() {
		if (serverSocket != null) {
			System.out.println("Shutting down server socket");
			try {
				if (!serverSocket.isClosed()) {
					serverSocket.close();
				}
				serverSocket = null;
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

	public synchronized static ArrayList<Player> getPlayers() {
		return players;
	}
	
	public synchronized static ArrayList<Obstacle> getObstacles() {
		return obstacles;
	}

	public synchronized static void addPlayer(AddPlayerRequest addPlayerRequest) {
		for (Player player : players) {
			if (player.getPlayerId() == addPlayerRequest.playerID()) {
				System.out.println("Received add player request with an existing player ID.");
				return;
			}
		}
		players.add(addPlayerRequest.player());
		try {
			updatePlayers();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static synchronized void updatePlayers() throws IOException {
		// System.out.println("Send update players to all connections size = " +
		// connections.size());
		UpdatePlayerResponse response = new UpdatePlayerResponse("127.0.0.1", players);
		Data data = new Data(DataType.UPDATE_PLAYER_RESPONSE, response);
		for (PiggyConnection c : connections) {
			// System.out.println(
			// "Send update player response to connection " + c.id() + " : " + response);
			c.send(data);
		}
	}
	
	public static synchronized void updateObstacles() throws IOException {
		// System.out.println("Send update players to all connections size = " +
		// connections.size());
		UpdateObstacleResponse response = new UpdateObstacleResponse("127.0.0.1", obstacles);
		Data data = new Data(DataType.UPDATE_OBSTACLE_RESPONSE, response);
		for (PiggyConnection c : connections) {
			// System.out.println(
			// "Send update obstacle response to connection " + c.id() + " : " + response);
			c.send(data);
		}
	}
	
	public static synchronized ArrayList<PiggyConnection> getConnections() {
		return connections;
	}
	
	public static void ready(int id) {
		switch (id) {
		case 0:
			player1Ready = true;
			break;
		case 1:
			player2Ready = true;
			break;
		default:
			break;
		}
	}
	
	public static boolean isReady(int id) {
		switch (id) {
		case 0:
			return player1Ready;
		case 1: 
			return player2Ready;
		default:
			return false;
		}
	}

}
