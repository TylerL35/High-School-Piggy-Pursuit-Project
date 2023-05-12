package sprites;

import java.util.List;

import processing.core.PImage;
/**
 * Player is the superclass for user-controlled players that have health and various abilities. 
 * @author Tyler (Lead)
 *
 */
public class Player extends Sprite{
	
	//cooldowns for abilities
	private int cooldown1;
	private int cooldown2;
	private int cooldown3;
	
	//x and y velocities
	private double accelerationFactor;
	private double maxVelocity;
	private double xVel, yVel;
	
	private int health;
	
	//static fields
	public static final int RIGHT = 0;
	public static final int LEFT = 1;
	public static final int UP = 2;
	public static final int DOWN = 3;
	
	/**
	 * 
	 * @param img image to use for player
	 * @param x x location of player
	 * @param y y location of player
	 * @param w width
	 * @param h height
	 * @param c1 cool down time for ability 1
	 * @param c2 cool down time for ability 2
	 * @param c3 cool down time for ability 3
	 */
	public Player(PImage img, double x, double y, int w, int h, int c1, int c2, int c3, double accelerationFactor, double maxVelocity) {
		super(img, x, y, w, h);
		cooldown1 = c1;
		cooldown2 = c2;
		cooldown3 = c3;
		this.accelerationFactor = accelerationFactor;
		this.maxVelocity = maxVelocity;
		this.health = 100;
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
	
	public void setAccelerationFactor(double n) {
		this.accelerationFactor = n;
	}
	public void setMaxVelocity(double n) {
		this.maxVelocity = n;
	}
	public double getAccelerationFactor() {
		return this.accelerationFactor;
	}
	public double getMaxVelocity() {
		return this.maxVelocity;
	}
	
	public void reflectX()
	{
		xVel = -xVel;
	}
	
	public void reflectY()
	{
		yVel = -yVel;
	}
	
	public void act(List<Sprite> obstacles)
	{
		double maxX;
		double maxY;
		double minX;
		double minY;
		
		for (Sprite s : obstacles)
		{
			
			
		}
	}
	
	public int getHealth() {
		return this.health;
	}
	
	public void dealDamage(int damage) {
		this.health -= damage;
	}

}
