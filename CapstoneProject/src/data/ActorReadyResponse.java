package data;

import java.io.Serializable;
/**
 * The ActorReadyResponse class represents an actor ready response from server to client
 * 
 * 
 * @author larry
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
