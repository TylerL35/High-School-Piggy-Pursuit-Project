package piggy.client;

import static data.Constant.SERVER_PORT;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;

import data.Actor;
import data.ActorRequest;
import data.ActorResponse;

public class PiggyClient implements Runnable {

	private final Socket socket;
	private final ObjectOutputStream output;
	private Actor actor = Actor.UNKNOWN;

	public PiggyClient(String hostname) throws Exception {
		socket = new Socket(hostname, SERVER_PORT);
		socket.setKeepAlive(true);
		output = new ObjectOutputStream(socket.getOutputStream());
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
					System.out.println("Server assigned role " + actor + " to me");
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
}
