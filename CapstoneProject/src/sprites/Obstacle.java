package sprites;

import processing.core.PImage;

/**
 * This class represents an Obstacle. 
 * Obstacles are Sprites that obstruct the movement of Players. 
 * Objects of this class can be destroyed (removed from the screen they are in) by Players. 
 * @author Tyler (Lead)
 *
 */
public class Obstacle extends Sprite{

	public Obstacle(PImage img, int x, int y, int w, int h) {
		super(img, x, y, w, h);
		// TODO Auto-generated constructor stub
	}

}
