package sprites;

import java.util.ArrayList;
import java.util.List;

import data.Actor;
import data.Image;

/**
 * This subclass of Player represents the opponent to the in-game Piggy - it has unique abilities which allow it to interact
 * with other entities in the game. 
 * 
 * This overrides Player's methods to implement the specific
 * behavior of the Farmer. 
 * 
 * @author Matthew 
 */
public class Farmer extends Player {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6201111639069630227L;
	private boolean isSlowed;
	private int slowedCountdown;
	
	private boolean isBoosted;
	private int boostCountdown;
	
	/**
	 * Constructs an object of type Farmer
	 * 
	 * @param playerId the id of this player
	 * @param img      the image representation of this Farmer
	 * @param x        the X location
	 * @param y        the Y location
	 */
	public Farmer(int playerId, double x, double y) {
		super(playerId, x, y, Image.of(Actor.FARMER, true).width(), Image.of(Actor.FARMER, true).height(), 3, 10, 5, 0.2, 2.5, 10);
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
		
		if(boostCountdown > 0) {
			boostCountdown--;
		}
		if(boostCountdown == 0) {
			isBoosted = false;
		}
		
		if(isSlowed) {
			setxVel(getxVel()*0.9);
			setyVel(getyVel()*0.9);
		}
		if(isBoosted) {
			super.act();
			super.act();
			super.act();
			super.act();
		}
		
		super.act();
	}

	public void reduceSpeed() {
		slowedCountdown = 120;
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
	public void ability2(Player other) {
		
		Obstacle newTrap = new Obstacle(this.getCenterX() - 20, this.getCenterY() - 20, 40, 40);
		other.addTrap(newTrap);
		
		super.ability2(other);
//		System.out.println("Did farmer thing");
//		boostCountdown = 180;
//		isBoosted = true;
		
		

	}

	/**
	 * Grapple Hook
	 */
	@Override
	public void ability3(ArrayList<Obstacle> obstacles) {
		super.ability3(obstacles);
		this.setxVel(0);
		this.setyVel(0);
		
		float newX = (float) (getX() - Math.cos(getDir()) * 100);
		float newY = (float) (getY() - Math.sin(getDir()) * 100);
		
		boolean shouldMove = true;
		for(Obstacle other : obstacles) {
			if(other.contains(newX, newY)) shouldMove = false;
		}
		if(shouldMove) {
			this.moveToLocation(newX, newY);
		}
	}

	@Override
	Image getImage() {
		return Image.of(Actor.FARMER, true);
	}

}
