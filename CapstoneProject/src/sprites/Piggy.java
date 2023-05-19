package sprites;
import java.util.List;
/**
 * This class represents a Piggy. 
 * The Piggy IS-A player that with three abilities that can move and interact with other Sprites.
 * @author Matthew Ng (Lead)
 */
import processing.core.PImage;

/**
 * Piggy is a subclass of Player that has abilities which allow it to interact with other Sprites in the game. 
 * This class represents the opponent to the Farmer.
 * @author Matthew Ng (Lead)
 */
public class Piggy extends Player {
	/**
	 * 
	 */
	private static final long serialVersionUID = -1095984914083109147L;
	public static final int PIGGY_WIDTH = 69;
	public static final int PIGGY_HEIGHT = 57;
	
	private PImage norm;
	private PImage invis;
	private int invisCountdown;
	/**
	 * Constructs an object of type Piggy
	 * @param img 
	 * @param img the image representation of this Piggy
	 * @param x the X location
	 * @param y the Y location
	 */
	public Piggy(PImage img, PImage img2, double x, double y) {
		super(img, x, y, PIGGY_WIDTH, PIGGY_HEIGHT, 0, 5, 5, 0.2, 4);
		norm = img;
		invis = img2;
		invisCountdown = 0;
	}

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

	public void act(List<Obstacle> obstacles) {
		
		// for invisibility
		if (invisCountdown > 0) {
			invisCountdown -= 1;
		}
		if (invisCountdown == 0) {
			setImg(norm);
		}
		
		super.act(obstacles);
		
		x += super.getxVel();
		y += super.getyVel();
		
	}

	/**
	 * Mudball ability
	 * Throws a mudball that slows down the Farmer
	 * Upon pressing '1'
	 */
	public void ability1() {
		
	}

	/**
	 * Camo ability
	 * Upon '2'
	 * This piggy turns invisible temporarily
	 */
	public void ability2() {
		super.ability2();
		this.invisCountdown = 180;
		setImg(invis);
	}

	/**
	 * Roll/Dash ability
	 * Upon '3'
	 * This piggy dashes forward, ignoring obstructions from obstacles
	 */
	public void ability3() {
		super.ability3();
		this.setxVel(0);
		this.setyVel(0);
		this.moveToLocation(getX() - Math.cos(getDir()) * 200, getY() - Math.sin(getDir()) * 200);
		
	}
	

}
