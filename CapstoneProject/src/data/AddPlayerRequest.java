package data;

import java.io.Serializable;

import sprites.Player;

/**
 * This represents a client request to add a Player - when received, the server adds a Player to its list. 
 * 
 * 
 * @author larry
 *
 */
public class AddPlayerRequest implements Serializable {

	/**
	 * Auto generated serial version UID
	 */
	private static final long serialVersionUID = 1064969104559081037L;
	private final String hostname;
	private final Player player;

	public AddPlayerRequest(String hostname, Player player) {
		this.hostname = hostname;
		this.player = player;
	}

	public Player player() {
		return this.player;
	}

	public int playerID() {
		return this.player.getPlayerId();
	}

	public String hostname() {
		return this.hostname;
	}

	@Override
	public String toString() {
		return "hostname=" + hostname + ", player=" + player;
	}
}
