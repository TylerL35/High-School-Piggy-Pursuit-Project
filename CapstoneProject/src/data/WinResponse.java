package data;

import java.io.Serializable;

/**
 * class that represents a player winning response from server to client
 * 
 * 
 * @author larry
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
