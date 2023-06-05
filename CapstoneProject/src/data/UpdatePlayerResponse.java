package data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.stream.Collectors;

import sprites.Player;

/**
 *  This represents a response from the server to the client, providing updated information about players.
 * 
 * 
 * @author Larry
 *
 */
public class UpdatePlayerResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7449003688606471523L;
	private final long timestamp;
	private final String hostname;
	private final ArrayList<Player> players;

	public UpdatePlayerResponse(String hostname, ArrayList<Player> players) {
		this.timestamp = System.currentTimeMillis();
		this.hostname = hostname;
		this.players = new ArrayList<>(players);
	}

	public ArrayList<Player> players() {
		return this.players;
	}

	public String hostname() {
		return this.hostname;
	}

	@Override
	public String toString() {
		return "ts=" + timestamp + " hostname=" + hostname + ", players=["
				+ players.stream().map(i -> i == null ? "null" : i.toString()).collect(Collectors.joining(", ")) + "]";
	}
}
