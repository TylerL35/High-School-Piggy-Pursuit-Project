package data;

import java.io.Serializable;

public class ReadyRequest implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 645875570648218640L;
	private final String hostname;
	private final Integer id;

	public ReadyRequest(String hostname, Integer id) {
		this.hostname = hostname;
		this.id = id;
	}

	public Integer id() {
		return this.id;
	}

	public String hostname() {
		return this.hostname;
	}
}
