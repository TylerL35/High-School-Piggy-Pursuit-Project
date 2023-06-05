package piggy.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;
import java.net.SocketAddress;
import java.util.HashSet;
import java.util.Set;

import data.Actor;
import data.ActorReadyRequest;
import data.ActorReadyResponse;
import data.ActorRequest;
import data.ActorResponse;
import data.AddPlayerRequest;
import data.KeyPressedRequest;
import data.KeyReleasedRequest;
import data.MouseMovedRequest;
import data.UpdateCountdownResponse;

/**
 * The PiggyConnection class manages the connection between the server and each PiggyClient of each player.
 * @author Larry
 */
public class PiggyConnection implements Runnable {

	private final Actor role;
	private int id;
	private Set<Integer> keys;
	private SocketAddress piggyClientAddress;
	private final ObjectInputStream input;
	private final ObjectOutputStream output;
	private final PiggyManager manager;

	private boolean isReady;
	private double mouseX;
	private double mouseY;

	public PiggyConnection(Actor playerRole, int id, Socket socket) throws IOException {
		this.role = playerRole;
		this.id = id;
		this.manager = new PiggyManager(id, this);
		this.mouseX = 0;
		this.mouseY = 0;
		this.isReady = false;
		keys = new HashSet<Integer>();
		piggyClientAddress = socket.getRemoteSocketAddress();
		input = new ObjectInputStream(socket.getInputStream());
		output = new ObjectOutputStream(socket.getOutputStream());
	}

	// Listen to events sent by the Piggy client in this connection
	@Override
	public void run() {
		try {
			while (true) {
				Object message = input.readObject();
				if (message instanceof ActorRequest) {
					handleActorRequest((ActorRequest) message);
				} else if (message instanceof KeyPressedRequest) {
					handleKeyPressedRequest((KeyPressedRequest) message);
				} else if (message instanceof KeyReleasedRequest) {
					handleKeyReleasedRequest((KeyReleasedRequest) message);
				} else if (message instanceof AddPlayerRequest) {
					handleAddPlayerRequest((AddPlayerRequest) message);
				} else if (message instanceof MouseMovedRequest) {
					handleMouseMovedRequest((MouseMovedRequest) message);
				} else if (message instanceof ActorReadyRequest) {
					handleActorReadyRequest((ActorReadyRequest) message);
				}
			}
		} catch (ClassNotFoundException | IOException e) {
			e.printStackTrace();
			System.out.println("Connection issue detected, shutting down server");
			PiggyServer.shutDown();
		}
	}

	// Send data to the Piggy client in this connection
	public void send(Serializable message) throws IOException {
		output.writeObject(message);
	}

	private void handleActorRequest(ActorRequest request) throws IOException {
		System.out.println("Received actor request from [" + piggyClientAddress + "] " + request.hostname());
		System.out.println("Responding with role " + this.role);
		send(new ActorResponse(this.role, this.id));
	}

	private void handleActorReadyRequest(ActorReadyRequest request) throws IOException {
		this.isReady = true;
		System.out.println("Received actor ready from [" + piggyClientAddress + "] " + request.hostname());
		send(new ActorReadyResponse(request));
	}

	private void handleKeyPressedRequest(KeyPressedRequest request) throws IOException {
//		System.out.println("Received key pressed request from " + request.hostname());
		keys.add(request.keyID());
	}

	private void handleKeyReleasedRequest(KeyReleasedRequest request) throws IOException {
//		System.out.println("Received key released request from " + request.hostname());
		keys.remove(request.keyID());
	}

	private synchronized void handleAddPlayerRequest(AddPlayerRequest request) throws IOException {
		System.out.println("Recieved add player request: " + request);
		PiggyServer.addPlayer(request);
		new Thread(manager).start();
	}

	private synchronized void handleMouseMovedRequest(MouseMovedRequest request) throws IOException {
		// System.out.println("Recieved mouse moved request: " + request);

//		PiggyServer.getPlayers().get(id).turnToward(request.mouseX(), request.mouseY());
//		PiggyServer.updatePlayers();
		this.mouseX = request.mouseX();
		this.mouseY = request.mouseY();
	}

	/**
	 * method occurs whenever a key is pressed
	 * 
	 * @param code key pressed
	 * @return if parameter is within an arraylist of keys
	 */
	public boolean isPressed(Integer code) {
		return keys.contains(code);
	}

	public int id() {
		return id;
	};

	public double mouseX() {
		return this.mouseX;
	}

	public double mouseY() {
		return this.mouseY;
	}

	public boolean isReady() {
		return this.isReady;
	}
	
}
