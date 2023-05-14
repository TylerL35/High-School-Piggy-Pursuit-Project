package data;

import java.io.Serializable;

public class ActorResponse implements Serializable {

	/**
	 * Auto generated serial version UID
	 */
	private static final long serialVersionUID = -5701359306127010560L;
	private final Actor actor;

	public ActorResponse(Actor actor) {
		this.actor = actor;
	}

	public Actor actor() {
		return this.actor;
	}
}
