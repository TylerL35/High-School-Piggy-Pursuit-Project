package sprites;

import java.util.ArrayList;
import java.util.List;

import processing.core.PApplet;
import tyler.shapes.Line;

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

//	private Line l1, l2, l3, l4;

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

		double l = Math.sqrt((getWidth() / 2.0) * (getWidth() / 2.0) + (getHeight() / 2.0) * (getHeight() / 2.0));
//		l1 = Line.makeAngleLine(getCenterX(), getCenterY(), getDir() - Math.atan(height / width), (int) l);
//		l2 = Line.makeAngleLine(getCenterX(), getCenterY(), getDir() - Math.PI / 2 + Math.atan(width / height),
//				(int) l);
//		l3 = Line.makeAngleLine(getCenterX(), getCenterY(), getDir() - Math.PI + Math.atan(height / width), (int) l);
//		l4 = Line.makeAngleLine(getCenterX(), getCenterY(), getDir() - Math.PI * 3 / 2 + Math.atan(width / height),
//				(int) l);
//
//		double px1 = l1.getX2();
//		double py1 = l1.getY2();
//		double px2 = l2.getX2();
//		double py2 = l2.getY2();
//		double px3 = l3.getX2();
//		double py3 = l3.getY2();
//		double px4 = l4.getX2();
//		double py4 = l4.getY2();
//
//		l1 = new Line(px1, py1, px2, py2);
//		l2 = new Line(px2, py2, px3, py3);
//		l3 = new Line(px3, py3, px4, py4);
//		l4 = new Line(px4, py4, px1, py1);
	}

	/** Player Id */
	public int getPlayerId() {
		return playerId;
	}

	/**
	 * Ability 1 method
	 */
	public void ability1() {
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
		g.fill(0);
		g.textSize(14);
		g.text(Math.round((double) cd1 / 60) + "", (float) getX(), (float) getY() + 80);
		g.text(Math.round((double) cd2 / 60) + "", (float) getX() + 30, (float) getY() + 80);
		g.text(Math.round((double) cd3 / 60) + "", (float) getX() + 60, (float) getY() + 80);
		/*
		 * l1.draw(g); l2.draw(g); l3.draw(g); l4.draw(g);
		 */
	}
	
	public void moveMouse(double x, double y) {
		this.mouseX = x;
		this.mouseY = y;
	}
	
	public void act() {
		this.updateCD();
		x += getxVel();
		y += getyVel();
		if (getxVel() > 0.05) {
			setxVel(getxVel() - 0.05);
		} else if (getxVel() < -0.05) {
			setxVel(getxVel() + 0.05);
		} else {
			setxVel(0);
		}
		if (getyVel() > 0.05) {
			setyVel(getyVel() - 0.05);
		} else if (getyVel() < -0.05) {
			setyVel(getyVel() + 0.05);
		} else {
			setyVel(0);
		}
	}

	public void interactWithObstacles(List<Obstacle> obstacles) {
//		System.out.println(getDir());
		updateCD();
		boolean notouch = true;
		for (Obstacle s : obstacles) {

			double l = Math.sqrt((getWidth() / 2.0) * (getWidth() / 2.0) + (getHeight() / 2.0) * (getHeight() / 2.0));
//			l1 = Line.makeAngleLine(getCenterX(), getCenterY(),
//					getDir() + Math.atan(this.getHeight() / this.getWidth()), (int) l);
//
//			double px1 = l1.getX2();
//			double py1 = l1.getY2();
//			double px2 = l2.getX2();
//			double py2 = l2.getY2();
//			double px3 = l3.getX2();
//			double py3 = l3.getY2();
//			double px4 = l4.getX2();
//			double py4 = l4.getY2();
//			
//			l1 = new Line(px1, py1, px2, py2);
//			l2 = new Line(px2, py2, px3, py3);
//			l3 = new Line(px3, py3, px4, py4);
//			l4 = new Line(px4, py4, px1, py1);

//			ArrayList<Boolean> touched = s.sidesTouched(l1, l2, l3, l4);
//
//			if (touched.get(0) || touched.get(2)) {
//
//				yVel = -yVel;
//				super.moveToLocation(prevX, prevY);
//				notouch = false;
//			}
//			if (touched.get(1) || touched.get(3)) {
//
//				xVel = -xVel;
//				super.moveToLocation(prevX, prevY);
//				notouch = false;
//			}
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
