package data;

import java.io.Serializable;

/**
 * class that represents a key released request from client to server
 * 
 * 
 * @author larry
 *
 */
public class KeyReleasedRequest implements Serializable {

	
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 2647182328723855695L;
	private final String hostname;
	private final Integer keyID;
	private final Integer playerID;

	public KeyReleasedRequest(String hostname, Integer keyID, Integer playerID) {
		this.hostname = hostname;
		this.keyID = keyID;
		this.playerID = playerID;
	}

	public Integer keyID() {
		return this.keyID;
	}

	public Integer playerID() {
		return this.playerID;
	}
	
	public String hostname() {
		return this.hostname;
	}
}
