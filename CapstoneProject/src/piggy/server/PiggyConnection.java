package piggy.server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;

import data.Actor;
import data.ActorRequest;
import data.ActorResponse;

public class PiggyConnection implements Runnable {

	private final Actor role;
	private final ObjectInputStream input;
	private final ObjectOutputStream output;

	public PiggyConnection(Actor playerRole, Socket socket) throws IOException {
		this.role = playerRole;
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
		System.out.println("Received actor request from " + request.hostname());
		System.out.println("Responding with role " + this.role);
		send(new ActorResponse(this.role));
	}
}
