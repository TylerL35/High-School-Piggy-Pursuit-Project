package sprites;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.List;

import processing.core.PApplet;
import processing.core.PVector;
import tyler.shapes.Circle;
//import tyler.shapes.Circle;

/**
 * Player is the superclass for user-controlled players that possess health and
 * various abilities. Players can move around the game world, interact with
 * obstacles, and engage in combat with other players.
 * 
 * @author Tyler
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

	private boolean touch;
	
	// x and y velocities
	private double accelerationFactor;
	private double maxVelocity;
	private double xVel, yVel;

	private double prevX, prevY;

	private double mouseX;
	private double mouseY;

	private int health;

	private Circle hBox;

	// static fields
	public static final int RIGHT = 0;
	public static final int LEFT = 1;
	public static final int UP = 2;
	public static final int DOWN = 3;
	private ArrayList<Obstacle> traps;
	private int mass;
	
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
			double maxVelocity, int mass) {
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
		hBox = new Circle(this.getCenterX(), this.getCenterY(), this.getWidth() / 2);
		this.mass = mass;
		touch = false;
		traps = new ArrayList<Obstacle>();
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
	public void ability2(Player other) {
		cd2 = cooldown2 * 60;
	}

	/**
	 * Ability 3 method
	 */
	public void ability3(ArrayList<Obstacle> obstacles) {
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
		
		for (Obstacle trap : traps)
		{
			g.fill(255, 0, 0);
			trap.draw(g);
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

		double dist = Point2D.distance(this.getCenterX(), this.getCenterY(), other.getCenterX(), other.getCenterY());
		if (dist <= hBox.getRad() + other.getHBox().getRad() && !touch)
		{
			touch = true;
			double newVelX1 = (xVel * (mass - other.getMass()) + (2 * other.getMass() * other.getxVel())) / (mass + other.getMass());
			double newVelY1 = (yVel * (mass - other.getMass()) + (2 * other.getMass() * other.getyVel())) / (mass + other.getMass());
			double newVelX2 = (other.getxVel() * (other.getMass() - mass) + (2 * mass * xVel)) / (mass + other.getMass());
			double newVelY2 = (other.getyVel() * (other.getMass() - mass) + (2 * mass * yVel)) / (mass + other.getMass());

			
			xVel = newVelX1;
			yVel = newVelY1;
			other.setxVel(newVelX2);
			other.setyVel(newVelY2);
			
			
		}
		else 
		{
			touch = false;
		}


	}

	public int getMass()
	{
		return mass;
	}
	
	public void setMass(int m)
	{
		mass = m;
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

	public ArrayList<Obstacle> getTraps()
	{
		return traps;
	}
	
	public void addTrap(Obstacle o)
	{
		traps.add(o);
	}
	
	@Override
	public String toString() {
		return "playerId=" + this.playerId + " super=" + super.toString();
	}
}
