package sprites;

import java.awt.Color;
import java.awt.geom.Rectangle2D;

import data.Image;
import processing.core.PApplet;

/**
 * Sprite is the base class for all entities that have an image and coordinate
 * position. A Sprite object is able to move and draw itself.
 * 
 * @author Tyler (lead)
 *
 */

public abstract class Sprite extends Rectangle2D.Double {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3222093595953582002L;
	// FIELDS
	private double dir;

	// CONSTRUCTORS

	/**
	 * Constructor for sprite with no image
	 * 
	 * @param x x location
	 * @param y y location
	 * @param w width
	 * @param h height
	 */
	public Sprite(double x, double y, double w, double h) {
		super(x, y, w, h);
		dir = 0;
	}

	/**
	 * Moves sprite to location
	 * 
	 * @param x x value to move to
	 * @param y y value to move to
	 */
	public void moveToLocation(double x, double y) {
		super.x = x;
		super.y = y;
	}

	/**
	 * Changes x and y values by given amount
	 * 
	 * @param x change in x value
	 * @param y change in y value
	 */
	public void moveByAmount(double x, double y) {
		super.x += x;
		super.y += y;
	}

	/**
	 * 
	 * @param windowWidth
	 * @param windowHeight
	 */
	public void applyWindowLimits(int windowWidth, int windowHeight) {
		x = Math.min(x, windowWidth - width);
		y = Math.min(y, windowHeight - height);
		x = Math.max(0, x);
		y = Math.max(0, y);
	}

	abstract Image getImage();

	public void draw(PApplet g) {
		Image image = getImage();
		if (image != null) {
			g.pushMatrix();
			g.translate((float) (x + width / 2), (float) (y + height / 2));

			g.rotate((float) (dir));
			g.image(image.pImage(), (int) (-width / 2), (int) (-height / 2), (int) width, (int) height);
			g.popMatrix();
		} else {
			g.rect((float) x, (float) y, (float) width, (float) height);
		}

	}

	public void turnToward(double x, double y) {
		dir = Math.atan((this.getCenterY() - y) / (this.getCenterX() - x)) + Math.PI;
		if (this.getCenterX() > x)
			dir += Math.PI;

	}

	public double getDir() {
		return dir;
	}

	@Override
	public double getX() {
		return this.x;
	}

	@Override
	public double getY() {
		return this.y;
	}
}
