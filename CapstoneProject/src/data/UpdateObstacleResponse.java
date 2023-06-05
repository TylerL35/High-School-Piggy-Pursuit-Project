package data;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.stream.Collectors;

import sprites.Obstacle;

/**
 * This represents a response from the server to the client, encapsulating updated information about Obstacles.
 * 
 * @author Larry
 *
 */
public class UpdateObstacleResponse implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = -4365354372733045717L;
	private final long timestamp;
	private final String hostname;
	private final ArrayList<Obstacle> obstacles;

	public UpdateObstacleResponse(String hostname, ArrayList<Obstacle> obstacles) {
		this.timestamp = System.currentTimeMillis();
		this.hostname = hostname;
		this.obstacles = new ArrayList<>(obstacles);
	}

	public ArrayList<Obstacle> obstacles() {
		return this.obstacles;
	}

	public String hostname() {
		return this.hostname;
	}

	@Override
	public String toString() {
		return "ts=" + timestamp + " hostname=" + hostname + ", players=["
				+ obstacles.stream().map(i -> i == null ? "null" : i.toString()).collect(Collectors.joining(", ")) + "]";
	}
}
