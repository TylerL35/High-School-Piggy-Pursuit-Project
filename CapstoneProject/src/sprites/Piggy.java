package sprites;

import java.util.ArrayList;
import java.util.List;

import data.Actor;
import data.Image;

/**
* This subclass of Player represents the opponent to the in-game Farmer - it has unique abilities which allow it to interact
* with other entities in the game. 
* 
* This overrides Player's methods to implement the specific
* behavior of the Piggy. 
* 
* @author Matthew 
*/
public class Piggy extends Player {
	/**
	 * 
	 */
	private static final long serialVersionUID = -1095984914083109147L;

	private int invisCountdown;
	private boolean isVisible;
	private int trapped;
	
	/**
	 * Constructs an object of type Piggy
	 * 
	 * @param playerId the id of this player
	 * @param x        the X location
	 * @param y        the Y location
	 */
	public Piggy(int playerId, double x, double y) {
		super(playerId, x, y, Image.of(Actor.PIGGY, true).width(), Image.of(Actor.PIGGY, true).height(), 5, 5, 5, 0.2, 4 , 3);
		isVisible = true;
		invisCountdown = 0;
		trapped = 0;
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

		// for invisibility
		if (invisCountdown > 0) {
			invisCountdown -= 1;
		}
		if (invisCountdown == 0) {
			isVisible = true;
		}
		
		ArrayList<Obstacle> toRemove = new ArrayList<Obstacle>();
		for (Obstacle o : super.getTraps())
		{
			if (this.intersects(o))
			{
				toRemove.add(o);
				trapped += 80;
			}
			
		}
		
		for (Obstacle o : toRemove)
		{
			super.getTraps().remove(o);
		}
		super.act();

		if (trapped > 0)
		{
			super.setxVel(super.getxVel() / 2);
			super.setyVel(super.getyVel() / 2);
			trapped--;
		}
	}

	/**
	 * Mudball ability Throws a mudball that slows down the Farmer Upon pressing '1'
	 */
	@Override
	public void ability1(Player other) {
		super.ability1(other);
		double dist = Math.sqrt((x-other.x)*(x-other.x)+(y-other.y)*(y-other.y));
		//TODO add rake animation 
		if(dist <= 450) {
			((Farmer) other).reduceSpeed();
		}
	}

	/**
	 * Camo ability Upon '2' This piggy turns invisible temporarily
	 */
	@Override
	public void ability2(Player other) {
		super.ability2( other);
		this.invisCountdown = 180;
		isVisible = false;
	}

	/**
	 * Roll/Dash ability Upon '3' This piggy dashes forward, ignoring obstructions
	 * from obstacles
	 */
	@Override
	public void ability3(ArrayList<Obstacle> obstacles) {
		super.ability3(obstacles);
		this.setxVel(0);
		this.setyVel(0);
		this.moveToLocation(getX() - Math.cos(getDir()) * 200, getY() - Math.sin(getDir()) * 200);

	}
	
	public boolean isVisible() {
		return this.isVisible;
	}

	@Override
	Image getImage() {
		return Image.of(Actor.PIGGY, isVisible);
	}
	
	

}
