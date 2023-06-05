package data;

import java.io.Serializable;

/**
 * This represents a response from the server to the client, providing updated information on the in-game countdown timer.
 * 
 * @author Larry
 *
 */
public class UpdateCountdownResponse implements Serializable {

	private static final long serialVersionUID = -8992902195461604305L;
	private final Integer countdown;
	private final String hostname;

	public UpdateCountdownResponse(String hostname, Integer countdown) {
		this.hostname = hostname;
		this.countdown = countdown;
	}

	public Integer countdown() {
		return this.countdown;
	}

	public String hostname() {
		return this.hostname;
	}
}
