package data;

import java.io.Serializable;

public class ReadyResponse implements Serializable {

	

	/**
	 * 
	 */
	private static final long serialVersionUID = 836299198938065442L;
	private final String hostname;

	public ReadyResponse(String hostname) {
		this.hostname = hostname;
	}

	public String hostname() {
		return this.hostname;
	}
}
