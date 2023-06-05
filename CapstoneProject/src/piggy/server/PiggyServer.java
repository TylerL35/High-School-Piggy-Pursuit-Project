/**
 * 
 */
package piggy.server;

import static data.Constant.SERVER_PORT;


import java.io.IOException;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JOptionPane;

import data.Actor;
import data.AddPlayerRequest;
import data.Data;
import data.DataType;
import data.UpdateCountdownResponse;
import data.UpdateObstacleResponse;
import data.UpdatePlayerResponse;
import data.WinResponse;
import sprites.Obstacle;
import sprites.Player;

/**
 * This represents the server for the game - it receives actions from PiggyClients
 * and pushes updates to the clients regarding the Players' state. PiggyClients can connect to this server.
 * 
 * Note: The server is designed to accommodate a maximum of 2 players.
 * 
 * @author Larry
 *
 */
public class PiggyServer {

	private static ServerSocket serverSocket = null;
	private static List<Actor> playerRoles = new ArrayList<>();
	private static ArrayList<Player> players = new ArrayList<Player>();
	private static ArrayList<PiggyConnection> connections = new ArrayList<PiggyConnection>();
	private static ArrayList<Obstacle> obstacles = new ArrayList<Obstacle>();
	
	private static int countdown = 120 * 60;

	private static final int MAX_PLAYERS = 2;
	
	private static boolean gameOver = false;

	public static void main(String[] args) throws IOException {
		playerRoles.add(Actor.FARMER);
		playerRoles.add(Actor.PIGGY);
		obstacles.add(new Obstacle(0, 0, 800, 10));
		obstacles.add(new Obstacle(0, 0, 10, 800));
		obstacles.add(new Obstacle(0, 790, 800, 10));
		obstacles.add(new Obstacle(790, 0, 10, 800));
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

		try {
			serverSocket = new ServerSocket(SERVER_PORT);
			System.out.println("Listening on server " + getServerHostAddress() + ", port " + SERVER_PORT);
			
			new Thread(new Runnable() {

				@Override
				public void run() {
					// TODO Auto-generated method stub
					JFrame frame = new JFrame();
					frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
					JOptionPane.showMessageDialog(frame, "Listening on server " + getServerHostAddress() + ", port " + SERVER_PORT);
					frame.setVisible(false);
				}
			}).start();
			

			while (true) {
				Socket socket = serverSocket.accept();
				System.out.println("Connected from a client");
				if (connections.size() < MAX_PLAYERS) {
					Actor role = playerRoles.isEmpty() ? Actor.UNKNOWN : playerRoles.remove(0);
					PiggyConnection c = new PiggyConnection(role, connections.size(), socket);
					new Thread(c).start();
					connections.add(c);
					if (connections.size() == MAX_PLAYERS) {
						updateObstacles();
					}
				} else {
					System.out.println("No room for new players, rejecting the new connection.");
					socket.close();
				}
			}
		} catch (Exception e) {
			shutDown();
		}
	}

	private static String getServerHostAddress() {
		ArrayList<InterfaceAddress> ipAddresses = new ArrayList<>();
		try {
			Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
			while (networkInterfaces.hasMoreElements()) {
				NetworkInterface networkInterface = networkInterfaces.nextElement();
				if (!networkInterface.isUp()) {
					continue; // skip downed network interface
				}
				for (InterfaceAddress interfaceAddress : networkInterface.getInterfaceAddresses()) {
					if (interfaceAddress.getAddress().isSiteLocalAddress()) {
						ipAddresses.add(interfaceAddress);
					}
				}
			}
		} catch (SocketException e) {
			e.printStackTrace();
		}
		ipAddresses.sort(new Comparator<InterfaceAddress>() {
			@Override
			public int compare(InterfaceAddress o1, InterfaceAddress o2) {
				return Integer.compare(o1.getAddress().getAddress().length, o2.getAddress().getAddress().length);
			}
		});
		return ipAddresses.get(0).getAddress().getHostAddress();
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
	
	public static synchronized void updateCD() {
		countdown--;
	}
	
	public static synchronized void updateCountdown() throws IOException { 
		UpdateCountdownResponse response = new UpdateCountdownResponse("127.0.0.1", countdown);
		for (PiggyConnection c : connections) {
			c.send(response);
		}
	}
	
	public static int getCountdown() {
		return countdown;
	}
	
	public static synchronized void makeWinner(String winner) throws IOException {
		WinResponse response = null;
		if (winner.equals("piggy")) {
			response = new WinResponse("127.0.0.1", "piggy");
		} else if (winner.equals("farmer")) {
			response = new WinResponse("127.0.0.1", "farmer");
		}
		for (PiggyConnection c : connections) {
			c.send(response);
		}
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		shutDown();
	}
	
	public static void gameOver() {
		gameOver = true;
	}
	
	public static boolean isGameOver() {
		return gameOver;
	}
	
}
