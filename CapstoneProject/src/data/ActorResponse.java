package data;

import java.io.Serializable;

/**
 * class that represents an actor role response from server to client
 * 
 * 
 * @author Larry
 *
 */
public class ActorResponse implements Serializable {

	/**
	 * Auto generated serial version UID
	 */
	private static final long serialVersionUID = -5701359306127010560L;
	private final Actor actor;
	private final Integer playerID;

	public ActorResponse(Actor actor, Integer id) {
		this.actor = actor;
		this.playerID = id;
	}
	public Integer playerID() {
		return playerID;
	}

	public Actor actor() {
		return this.actor;
	}
}
