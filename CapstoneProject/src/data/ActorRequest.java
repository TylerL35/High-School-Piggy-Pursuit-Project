package data;

import java.io.Serializable;

/**
 * The ActorRequest class represents a get actor type request from client to server
 * 
 * 
 * @author larry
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
