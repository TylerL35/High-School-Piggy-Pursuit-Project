package data;

import java.io.Serializable;
import java.util.ArrayList;

import sprites.Player;

public class UpdatePlayerResponse implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 7449003688606471523L;
	private final String hostname;
	private final ArrayList<Player> players;

	public UpdatePlayerResponse(String hostname, ArrayList<Player> players) {
		this.hostname = hostname;
		this.players = players;
	}

	public ArrayList<Player> players() {
		return this.players;
	}
	
	public String hostname() {
		return this.hostname;
	}
}
