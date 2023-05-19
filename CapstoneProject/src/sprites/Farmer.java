package sprites;
import java.util.List;

import processing.core.PImage;

/**
 * Farmer is a subclass of Player that has abilities which allow it to interact with other Sprites in the game. 
 * This class represents the opponent to the Piggy.  
 * @author Matthew Ng (Lead)
 */
public class Farmer extends Player{
	
	public static final int FARMER_WIDTH = 69;
	public static final int FARMER_HEIGHT = 57;
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -6201111639069630227L;
	/**
	 * Constructs an object of type Farmer 
	 * @param img the image representation of this Farmer
	 * @param x the X location
	 * @param y the Y location
	 */
	public Farmer(PImage img, int x, int y) {
		super(img, x, y, FARMER_WIDTH, FARMER_HEIGHT, 0, 0, 0, 0.2, 1);
		// TODO Auto-generated constructor stub
	}
	public void walk(int dir) {
		setxVel(getxVel() + .5 * dir);
		
	}

	public void jump() {
		setyVel(getyVel() - 3);
	}

	public void act(List<Obstacle> obstacles) {
		
super.act(obstacles);
		
		x += super.getxVel();
		y += super.getyVel();
		
		
	}
	@Override
	public void ability1() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void ability2() {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void ability3() {
		// TODO Auto-generated method stub
		
	}

}
