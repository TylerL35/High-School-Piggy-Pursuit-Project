package data;

import java.io.Serializable;

/**
 * class that represents an update countdown response from server to client
 * 
 * 
 * @author larry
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
