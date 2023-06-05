package data;

import java.io.Serializable;
/**
 * This encapsulates information about a response to an ActorReadyRequest - the game doesn't begin until both the Piggy and Farmer send responses. .
 * 
 * 
 * @author Larry
 *
 */
public class ActorReadyResponse implements Serializable {

	/**
	 * Auto generated serial version UID
	 */
	private static final long serialVersionUID = 836299198938065442L;
	private final ActorReadyRequest originalRequest;

	public ActorReadyResponse(ActorReadyRequest originalRequest) {
		this.originalRequest = originalRequest;
	}

	public ActorReadyRequest request() {
		return this.originalRequest;
	}
}
