package data;

import java.io.Serializable;

/**
 * This represents a get Actor type request from client to server
 * 
 * 
 * @author Larry
 *
 */
public class ActorRequest implements Serializable {

	/**
	 * Auto generated serial version UID
	 */
	private static final long serialVersionUID = -3861401354237912119L;

	private final String hostname;
	private final Actor actor = Actor.UNKNOWN;

	public ActorRequest(String hostname) {
		this.hostname = hostname;
	}

	public Actor actor() {
		return this.actor;
	}

	public String hostname() {
		return this.hostname;
	}
}
