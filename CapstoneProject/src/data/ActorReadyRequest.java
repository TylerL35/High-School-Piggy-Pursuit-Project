package data;

import java.io.Serializable;
/**
 * This represents a request from a client to a server indicating that an actor is ready.
 * 
 * 
 * @author Larry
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
