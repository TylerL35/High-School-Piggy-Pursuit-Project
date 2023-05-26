package data;

import java.io.Serializable;

public class ReadyResponse implements Serializable {

	

	private final String hostname;

	public ReadyResponse(String hostname) {
		this.hostname = hostname;
	}

	public String hostname() {
		return this.hostname;
	}
}
