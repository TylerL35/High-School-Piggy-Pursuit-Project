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
	public static final int PIGGY_WIDTH = 70;
	public static final int PIGGY_HEIGHT = 60;
	
	private PImage norm;
	private PImage invis;
	private boolean isInvis;
	/**
	 * Constructs an object of type Piggy
	 * @param img 
	 * @param img the image representation of this Piggy
	 * @param x the X location
	 * @param y the Y location
	 */
	public Piggy(PImage img, PImage img2, int x, int y) {
		super(img, x, y, PIGGY_WIDTH, PIGGY_HEIGHT, 0, 0, 0, 0.2, 4);
		norm = img;
		invis = img2;
		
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

	public void act(List<Sprite> obstacles) {
		
//		setyVel(getyVel() + .3);
//		
		for (Sprite s : obstacles)
		{
			if (this.intersects(s))
			{
				super.setxVel(-super.getxVel());
				super.setyVel(-super.getyVel());
			}
		}
		
		x += super.getxVel();
		y += super.getyVel();
		
	}

	/**
	 * Mudball ability
	 * Throws a mudball that slows down the Farmer
	 * Upon pressing '1'
	 */
	public void ability1() {
		// TODO Auto-generated method stub
		
	}

	/**
	 * Camo ability
	 * Upon '2'
	 * This piggy turns invisible temporarily
	 */
	public void ability2() {
		this.isInvis = true;
	}

	/**
	 * Roll/Dash ability
	 * Upon '3'
	 * This piggy dashes forward, ignoring obstructions from obstacles
	 */
	public void ability3() {
		// TODO Auto-generated method stub
		
	}
	
	public boolean getInvis() {
		return this.isInvis;
	}


}
