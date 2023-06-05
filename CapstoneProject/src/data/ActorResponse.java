package data;

import java.io.Serializable;

/**
 * This encapsulates an Actor role assignment - when server receives this from client, the client determines which player is a Farmer/Piggy. 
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
