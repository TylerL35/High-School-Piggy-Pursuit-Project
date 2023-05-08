package sprites;

import processing.core.PImage;
/**
 * This class represents a player. 
 * A player IS-A Sprite. 
 * It has a hitpoints field associated with it, and can move itself or use one of its three gameplay abilities. 
 * @author Tyler (Lead)
 *
 */
public class Player extends Sprite{
	
	//cooldowns for abilities
	private int cooldown1;
	private int cooldown2;
	private int cooldown3;
	
	//x and y velocities
	private double xVel, yVel;
	
	/**
	 * 
	 * @param img image to use for player
	 * @param x x location of player
	 * @param y y location of player
	 * @param w width
	 * @param h height
	 * @param c1 coo ldown time for ability 1
	 * @param c2 cool down time for ability 2
	 * @param c3 cool down time for ability 3
	 */
	public Player(PImage img, int x, int y, int w, int h, int c1, int c2, int c3) {
		super(img, x, y, w, h);
		cooldown1 = c1;
		cooldown2 = c2;
		cooldown3 = c3;
		setxVel(0);
		setyVel(0);
	}
	
	/**
	 * Ability 1 method
	 */
	public void ability1() {}
	
	/**
	 * Ability 2 method
	 */
	public void ability2() {}
	
	/**
	 * Ability 3 method
	 */
	public void ability3() {}

	/**
	 * Getter for x velocity
	 * @return x velocity
	 */
	public double getxVel() {
		return xVel;
	}

	/**
	 * Setter for x velocity
	 * @param xVel new x velocity
	 */
	public void setxVel(double xVel) {
		this.xVel = xVel;
	}

	/**
	 * Getter for y velocity
	 * @return y velocity
	 */
	public double getyVel() {
		return yVel;
	}

	/**
	 * Setter for y velocity
	 * @param yVel new y velocity
	 */
	public void setyVel(double yVel) {
		this.yVel = yVel;
	}
	

}
