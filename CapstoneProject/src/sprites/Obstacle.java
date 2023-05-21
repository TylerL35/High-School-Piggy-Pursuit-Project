package sprites;

import java.util.ArrayList;

import data.Image;
import processing.core.PImage;
import tyler.shapes.Line;

/**
 * The Obstacle class is a Sprite that obstructs the movement of players.
 * Abilities may destroy or negate this class' effects.
 * 
 * @author Tyler (Lead)
 *
 */
public class Obstacle extends Sprite {

	/**
	 * 
	 */
	private static final long serialVersionUID = -7914521924114331409L;
	private Line l1, l2, l3, l4;
	ArrayList<Line> lines;

	public Obstacle(PImage img, double x, double y, double w, double h) {
		super(x, y, w, h);
		lines = new ArrayList<Line>(4);
		l1 = new Line(x, y, x + w, y);
		l2 = new Line(x + w, y, x + w, y + h);
		l3 = new Line(x + w, y + h, x, y + h);
		l4 = new Line(x, y + h, x, y);

		lines.add(l1);
		lines.add(l2);
		lines.add(l3);
		lines.add(l4);
	}

	public Obstacle(double x, double y, double w, double h) {
		super(x, y, w, h);
		lines = new ArrayList<Line>(4);
		l1 = new Line(x, y, x + w, y);
		l2 = new Line(x + w, y, x + w, y + h);
		l3 = new Line(x + w, y + h, x, y + h);
		l4 = new Line(x, y + h, x, y);

		lines.add(l1);
		lines.add(l2);
		lines.add(l3);
		lines.add(l4);
	}

	public ArrayList<Boolean> sidesTouched(Line l1, Line l2, Line l3, Line l4) {
		ArrayList<Boolean> touched = new ArrayList<Boolean>(4);

		for (int i = 0; i < 4; i++) {
			if (l1.isTouching(lines.get(i)) || l2.isTouching(lines.get(i)) || l3.isTouching(lines.get(i))
					|| l4.isTouching(lines.get(i))) {
				touched.add(true);
			} else {
				touched.add(false);
			}

		}
		return touched;
	}

	@Override
	Image getImage() {
		// No image
		return null;
	}
}
