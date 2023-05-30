package sprites;

import java.util.ArrayList;
import java.util.List;

import data.Actor;
import data.Image;

/**
 * Farmer is a subclass of Player that has abilities which allow it to interact
 * with other Sprites in the game. This class represents the opponent to the
 * Piggy.
 * 
 * @author Matthew Ng (Lead)
 */
public class Farmer extends Player {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6201111639069630227L;
	private boolean isSlowed;
	private int slowedCountdown;
	
	/**
	 * Constructs an object of type Farmer
	 * 
	 * @param playerId the id of this player
	 * @param img      the image representation of this Farmer
	 * @param x        the X location
	 * @param y        the Y location
	 */
	public Farmer(int playerId, double x, double y) {
		super(playerId, x, y, Image.of(Actor.FARMER, true).width(), Image.of(Actor.FARMER, true).height(), 3, 10, 5, 0.2, 1, 10);
		slowedCountdown = 0;
		// TODO Auto-generated constructor stub
	}

	@Override
	public void walk(int dir) {
		if (dir == Player.RIGHT)
			setxVel(getxVel() + getAccelerationFactor());
		if (getxVel() > getMaxVelocity()) {
			setxVel(getMaxVelocity());
		}
		if (dir == Player.LEFT)
			setxVel(getxVel() - getAccelerationFactor());
		if (getxVel() < -1 * getMaxVelocity()) {
			setxVel(-1 * getMaxVelocity());
		}
		if (dir == Player.UP)
			setyVel(getyVel() - getAccelerationFactor());
		if (getyVel() < -1 * getMaxVelocity()) {
			setyVel(-1 * getMaxVelocity());
		}
		if (dir == Player.DOWN)
			setyVel(getyVel() + getAccelerationFactor());
		if (getyVel() > getMaxVelocity()) {
			setyVel(getMaxVelocity());
		}
	}


	@Override
	public void act() {
		if(slowedCountdown > 0) {
			slowedCountdown--;
		}
		if(slowedCountdown == 0) {
			isSlowed = false;
		}
		
		if(isSlowed) {
			setxVel(getxVel()*0.5);
			setyVel(getyVel()*0.5);
		}
		super.act();
	}

	public void reduceSpeed() {
		slowedCountdown = 180;
		isSlowed = true;
	}
	
	@Override
	/**
	 * Rake ability
	 */
	public void ability1(Player other) {
		super.ability1(other);
		double dist = Math.sqrt((x-other.x)*(x-other.x)+(y-other.y)*(y-other.y));
		//TODO add rake animation 
		if(dist <= 100) {
			System.out.println("Farmer used RAKE ability!");
			other.dealDamage(25);
		}
	}   
  
	@Override
	/**
	 * Trap ability
	 */
	public void ability2() {
		super.ability2();
		System.out.println("Did farmer thing");
		// TODO Auto-generated method stub

	}

	/**
	 * Grapple Hook
	 */
	@Override
	public void ability3() {
		super.ability3();
		this.setxVel(0);
		this.setyVel(0);
		this.moveToLocation(getX() - Math.cos(getDir()) * 200, getY() - Math.sin(getDir()) * 200);

	}

	@Override
	Image getImage() {
		return Image.of(Actor.FARMER, true);
	}

}
