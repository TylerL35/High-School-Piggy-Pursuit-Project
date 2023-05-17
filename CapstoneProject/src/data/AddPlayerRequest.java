package data;

import java.io.Serializable;

import sprites.Player;

public class AddPlayerRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1064969104559081037L;
	private final String hostname;
	private final Player player;
	private final Integer playerID;

	public AddPlayerRequest(String hostname, Player player, Integer playerID) {
		this.hostname = hostname;
		this.player = player;
		this.playerID = playerID;
	}

	public Player player() {
		return this.player;
	}

	public Integer playerID() {
		return this.playerID;
	}
	
	public String hostname() {
		return this.hostname;
	}
}
