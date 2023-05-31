package data;

import java.io.Serializable;
/**
 * class that represents an actor ready request from client to server
 * 
 * 
 * @author larry
 *
 */
public class ActorReadyRequest implements Serializable {

	/**
	 * Auto generated serial version UID
	 */
	private static final long serialVersionUID = 645875570648218640L;
	private final String hostname;
	private final Integer id;

	public ActorReadyRequest(String hostname, Integer id) {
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
