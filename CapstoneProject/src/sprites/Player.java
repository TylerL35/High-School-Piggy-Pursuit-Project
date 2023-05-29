package sprites;

import java.util.ArrayList;
import java.util.List;

import processing.core.PApplet;
import processing.core.PVector;
import tyler.shapes.Circle;
//import tyler.shapes.Circle;

/**
 * Player is the superclass for user-controlled players that have health and
 * various abilities.
 * 
 * @author Tyler (Lead)
 *
 */
public abstract class Player extends Sprite {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3022327790266158378L;

	private final int playerId;

	// cooldowns for abilities
	private final int cooldown1;
	private final int cooldown2;
	private final int cooldown3;

	private int cd1;
	private int cd2;
	private int cd3;

	// x and y velocities
	private double accelerationFactor;
	private double maxVelocity;
	private double xVel, yVel;

	private double prevX, prevY;

	private double mouseX;
	private double mouseY;

	private int health;

	private Circle hBox;

	private PVector pos, vel;
	private double mass;
	
	// static fields
	public static final int RIGHT = 0;
	public static final int LEFT = 1;
	public static final int UP = 2;
	public static final int DOWN = 3;

	/**
	 * 
	 * @param x  x location of player
	 * @param y  y location of player
	 * @param w  width
	 * @param h  height
	 * @param c1 cool down time for ability 1
	 * @param c2 cool down time for ability 2
	 * @param c3 cool down time for ability 3
	 */
	public Player(int playerId, double x, double y, int w, int h, int c1, int c2, int c3, double accelerationFactor,
			double maxVelocity) {
		super(x, y, w, h);
		this.playerId = playerId;
		cooldown1 = c1;
		cooldown2 = c2;
		cooldown3 = c3;
		cd1 = 0;
		cd2 = 0;
		cd3 = 0;
		this.accelerationFactor = accelerationFactor;
		this.maxVelocity = maxVelocity;
		this.health = 100;
		setxVel(0);
		setyVel(0);
		prevX = x;
		prevY = y;
		this.mouseX = 0;
		this.mouseY = 0;
		pos = new PVector((float) this.getCenterX(), (float) this.getCenterY());
		vel = new PVector((float) xVel, (float) yVel);
		mass = 5;
		hBox = new Circle(this.getCenterX(), this.getCenterY(), this.getWidth() / 2);
	}

	/** Player Id */
	public int getPlayerId() {
		return playerId;
	}

	/**
	 * Ability 1 method
	 */
	public void ability1(Player other) {
		cd1 = cooldown1 * 60;
	}

	/**
	 * Ability 2 method
	 */
	public void ability2() {
		cd2 = cooldown2 * 60;
	}

	/**
	 * Ability 3 method
	 */
	public void ability3() {
		this.turnToward(this.mouseX, this.mouseY);
		cd3 = cooldown3 * 60;
	}

	/**
	 * Getter for x velocity
	 * 
	 * @return x velocity
	 */
	public double getxVel() {
		return xVel;
	}

	/**
	 * Setter for x velocity
	 * 
	 * @param xVel new x velocity
	 */
	public void setxVel(double xVel) {
		this.xVel = xVel;
	}

	/**
	 * Getter for y velocity
	 * 
	 * @return y velocity
	 */
	public double getyVel() {
		return yVel;
	}

	/**
	 * Setter for y velocity
	 * 
	 * @param yVel new y velocity
	 */
	public void setyVel(double yVel) {
		this.yVel = yVel;
	}

	public Circle getHBox()
	{
		return hBox;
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

	public void reflectX() {
		xVel = -xVel / 2;
	}

	public void reflectY() {
		yVel = -yVel / 2;
	}

	@Override
	public void draw(PApplet g) {
		this.turnToward(this.mouseX, this.mouseY);
		super.draw(g);
		if (this instanceof Piggy) {
			Piggy a = (Piggy) this;
			if (a.isVisible()) {
				this.drawHealthBar(g);
			}
		} else {
			this.drawHealthBar(g);
		}
//		g.fill(255);
//		g.strokeWeight(2);
//		g.rect((float) getX(), (float) getY(), 68, 10);
//		g.noStroke();
//		if (health < 40) {
//			g.fill(255, 0, 0);
//			g.rect((float) getX(), (float) getY(), (float) 68 / 100 * health, 10);
//		} else if (health < 60) {
//			g.fill(255, 165, 0);
//			g.rect((float) getX(), (float) getY(), (float) 68 / 100 * health, 10);
//		} else if (health < 80) {
//			g.fill(255, 255, 0);
//			g.rect((float) getX(), (float) getY(), (float) 68 / 100 * health, 10);
//		} else {
//			g.fill(0, 255, 127);
//			g.rect((float) getX(), (float) getY(), (float) 68 / 100 * health, 10);
//		}
//		g.fill(0);
//		g.textSize(14);
//		g.text(Math.round((double) cd1 / 60) + "", (float) getX(), (float) getY() + 80);
//		g.text(Math.round((double) cd2 / 60) + "", (float) getX() + 30, (float) getY() + 80);
//		g.text(Math.round((double) cd3 / 60) + "", (float) getX() + 60, (float) getY() + 80);
	}
	
	public void drawHealthBar(PApplet g) {
		g.fill(255);
		g.strokeWeight(2);
		g.rect((float) getX(), (float) getY(), 68, 10);
		g.noStroke();
		if (health < 40) {
			g.fill(255, 0, 0);
			g.rect((float) getX(), (float) getY(), (float) 68 / 100 * health, 10);
		} else if (health < 60) {
			g.fill(255, 165, 0);
			g.rect((float) getX(), (float) getY(), (float) 68 / 100 * health, 10);
		} else if (health < 80) {
			g.fill(255, 255, 0);
			g.rect((float) getX(), (float) getY(), (float) 68 / 100 * health, 10);
		} else {
			g.fill(0, 255, 127);
			g.rect((float) getX(), (float) getY(), (float) 68 / 100 * health, 10);
		}
	}
	
	public void drawCooldown(PApplet g) {
		g.fill(0);
		g.textSize(14);
		g.text(Math.round((double) cd1 / 60) + "", (float) getX(), (float) getY() + 80);
		g.text(Math.round((double) cd2 / 60) + "", (float) getX() + 30, (float) getY() + 80);
		g.text(Math.round((double) cd3 / 60) + "", (float) getX() + 60, (float) getY() + 80);
	}

	public void moveMouse(double x, double y) {
		this.mouseX = x;
		this.mouseY = y;
	}

	public void act() {
		this.updateCD();
		// Update x
							
		x += getxVel();
		if (getxVel() > 0.05) {
			setxVel(getxVel() - 0.05);
		} else if (getxVel() < -0.05) {
			setxVel(getxVel() + 0.05);
		} else {
			setxVel(0);
		}

		// Update y
		y += getyVel();
		if (getyVel() > 0.05) {
			setyVel(getyVel() - 0.05);
		} else if (getyVel() < -0.05) {
			setyVel(getyVel() + 0.05);
		} else {
			setyVel(0);
		}

	}

	public void interactWithObstacles(List<Obstacle> obstacles) {
		boolean notouch = true;

		hBox = new Circle(this.getCenterX(), this.getCenterY(), this.getHeight() / 2);
		for (Obstacle s : obstacles) {

			ArrayList<Boolean> touched = s.sidesTouched(hBox);
			if (touched != null) {
				if (touched.get(0) || touched.get(2)) {
					super.moveToLocation(prevX, prevY);
					reflectY();
					notouch = false;
				}
				if (touched.get(1) || touched.get(3)) {
					super.moveToLocation(prevX, prevY);
					reflectX();
					notouch = false;
				}
			}
		}
		if (notouch) {
			prevX = this.getX();
			prevY = this.getY();

		}
	}

	public int getHealth() {
		return this.health;
	}

	public void dealDamage(int damage) {
		this.health -= damage;
		if (health < 0) {
			health = 0;
		}
	}

	public int getCD(int ability) {
		if (ability == 1) {
			return this.cd1;
		}
		if (ability == 2) {
			return this.cd2;
		}
		if (ability == 3) {
			return this.cd3;
		}
		return 0;
	}

	public void updateCD() {
		if (cd1 > 0) {
			cd1 -= 1;
		}
		if (cd2 > 0) {
			cd2 -= 1;
		}
		if (cd3 > 0) {
			cd3 -= 1;
		}
	}

	public void collide(Player other)
	{
		pos = new PVector((float) this.getCenterX(), (float) this.getCenterY());
		vel = new PVector((float) xVel, (float) yVel);
		
		PVector distanceVect = PVector.sub(other.getPosVec(), pos);

		// Calculate magnitude of the vector separating the balls
		double distanceVectMag = distanceVect.mag();

		// Minimum distance before they are touching
		double minDistance = hBox.getRad() + other.getHBox().getRad();

		System.out.println(pos.x + ", " + pos.y + " | " + vel.x + ", " + vel.y);
		
		if (distanceVectMag <= minDistance) {
			System.out.println("toque");
			
			double distanceCorrection = (minDistance-distanceVectMag)/2.0;
			PVector d = distanceVect.copy();
			PVector correctionVector = d.normalize().mult((float) distanceCorrection);
			other.getPosVec().add(correctionVector);
			pos.sub(correctionVector);

			// get angle of distanceVect
			float theta  = distanceVect.heading();
			// precalculate trig values
			float sine = (float) Math.sin(theta);
			float cosine = (float) Math.cos(theta);

			/* bTemp will hold rotated ball positions. You 
           just need to worry about bTemp[1] position*/
			PVector[] bTemp = {
					new PVector(), new PVector()
			};

			/* this ball's position is relative to the other
           so you can use the vector between them (bVect) as the 
           reference point in the rotation expressions.
           bTemp[0].position.x and bTemp[0].position.y will initialize
           automatically to 0.0, which is what you want
           since b[1] will rotate around b[0] */
			bTemp[1].x  = cosine * distanceVect.x + sine * distanceVect.y;
			bTemp[1].y  = cosine * distanceVect.y - sine * distanceVect.x;

			// rotate Temporary velocities
			PVector[] vTemp = {
					new PVector(), new PVector()
			};

			vTemp[0].x  = cosine * vel.x + sine * vel.y;
			vTemp[0].y  = cosine * vel.y - sine * vel.x;
			vTemp[1].x  = cosine * other.getVelVec().x + sine * other.getVelVec().y;
			vTemp[1].y  = cosine * other.getVelVec().y - sine * other.getVelVec().x;

			/* Now that velocities are rotated, you can use 1D
           conservation of momentum equations to calculate 
           the final velocity along the x-axis. */
			PVector[] vFinal = {  
					new PVector(), new PVector()
			};

			// final rotated velocity for b[0]
			vFinal[0].x = (float) (((mass - other.m()) * vTemp[0].x + 2 * other.m() * vTemp[1].x) / (mass + other.m()));
			vFinal[0].y = vTemp[0].y;

			// final rotated velocity for b[0]
			vFinal[1].x = (float) (((other.m() - mass) * vTemp[1].x + 2 * mass * vTemp[0].x) / (mass + other.m()));
			vFinal[1].y = vTemp[1].y;

			// hack to avoid clumping
			bTemp[0].x += vFinal[0].x;
			bTemp[1].x += vFinal[1].x;

			/* Rotate ball positions and velocities back
           Reverse signs in trig expressions to rotate 
           in the opposite direction */
			// rotate balls
			PVector[] bFinal = { 
					new PVector(), new PVector()
			};

			bFinal[0].x = cosine * bTemp[0].x - sine * bTemp[0].y;
			bFinal[0].y = cosine * bTemp[0].y + sine * bTemp[0].x;
			bFinal[1].x = cosine * bTemp[1].x - sine * bTemp[1].y;
			bFinal[1].y = cosine * bTemp[1].y + sine * bTemp[1].x;

			// update balls to screen position
			other.getPosVec().x = pos.x + bFinal[1].x;
			other.getPosVec().y = pos.y + bFinal[1].y;

			pos.add(bFinal[0]);

			// update velocities
			vel.x = cosine * vFinal[0].x - sine * vFinal[0].y;
			vel.y = cosine * vFinal[0].y + sine * vFinal[0].x;
			xVel = vel.x;
			yVel = vel.y;
			other.getVelVec().x = cosine * vFinal[1].x - sine * vFinal[1].y;
			other.getVelVec().y = cosine * vFinal[1].y + sine * vFinal[1].x;
		}

	}
 
	public PVector getVelVec() 
	{
		return vel;
	}
	
	public PVector getPosVec()
	{
		return pos;
	}
	
	public double m()
	{
		return mass;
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

	@Override
	public String toString() {
		return "playerId=" + this.playerId + " super=" + super.toString();
	}
}
