package data;

import java.io.Serializable;

/**
 * class that represents a mouse moved request from client to server
 * 
 * 
 * @author larry
 *
 */
public class MouseMovedRequest implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = -8434724280214852663L;
	private final String hostname;
	private final Double mouseX;
	private final Double mouseY;

	public MouseMovedRequest(String hostname, Double mouseX, Double mouseY) {
		this.hostname = hostname;
		this.mouseX = mouseX;
		this.mouseY = mouseY;
	}

	public Double mouseX() {
		return this.mouseX;
	}

	public Double mouseY() {
		return this.mouseY;
	}
	
	public String hostname() {
		return this.hostname;
	}
}
