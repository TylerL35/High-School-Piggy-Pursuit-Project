package data;

import java.io.Serializable;

/**
 * This represents a response indicating a player's victory in the game, sent from the server to the client.
 * 
 * @author Larry
 *
 */
public class WinResponse implements Serializable {

	private static final long serialVersionUID = -1013249547027658462L;
	private final String winner;
	private final String hostname;

	public WinResponse(String hostname, String winner) {
		this.hostname = hostname;
		this.winner = winner;
	}

	public String winner() {
		return this.winner;
	}

	public String hostname() {
		return this.hostname;
	}
}
