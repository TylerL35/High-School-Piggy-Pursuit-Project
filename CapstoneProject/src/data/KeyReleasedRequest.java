package data;

import java.io.Serializable;

public class KeyReleasedRequest implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7021826508619561133L;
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
