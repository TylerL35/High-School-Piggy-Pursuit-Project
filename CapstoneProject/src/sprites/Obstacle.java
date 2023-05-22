package sprites;

import java.awt.geom.Point2D;
import java.util.ArrayList;

import processing.core.PImage;
import tyler.shapes.Circle;
import tyler.shapes.Line;


/**
 * The Obstacle class is a Sprite that obstructs the movement of players. Abilities may destroy or negate this class' effects. 
 * @author Tyler (Lead)
 *
 */
public class Obstacle extends Sprite{

	private Line l1, l2, l3, l4;
	public Obstacle(PImage img, double x, double y, double w, double h) {
		super(img, x, y, w, h);
		l1 = new Line(x, y, x + w, y);
		l2 = new Line(x + w, y, x + w, y + h);
		l3 = new Line(x + w, y + h, x, y+ h);
		l4 = new Line(x, y + h, x, y);
		
	}

	public Obstacle(double x, double y, double w, double h)
	{
		super(x, y, w, h);
		l1 = new Line(x, y, x + w, y);
		l2 = new Line(x + w, y, x + w, y + h);
		l3 = new Line(x + w, y + h, x, y+ h);
		l4 = new Line(x, y + h, x, y);
	
	}
	
	public ArrayList<Boolean> sidesTouched(Circle c)
	{
		ArrayList<Boolean> touched = new ArrayList<Boolean>(4);
		double cx = c.getX();
		double cy = c.getY();
		
		if (Point2D.distance(cx, cy, cx, l1.getY()) <= c.getRad())
			touched.add(true);
		else 
			touched.add(false);
		
		if (Point2D.distance(cx, cy, l2.getX(), cy) <= c.getRad())
			touched.add(true);
		else 
			touched.add(false);
		
		if (Point2D.distance(cx, cy, cx, l3.getY()) <= c.getRad())
			touched.add(true);
		else 
			touched.add(false);
		
		if (Point2D.distance(cx, cy, l4.getX(), cy) <= c.getRad())
			touched.add(true);
		else 
			touched.add(false);
		
		return touched;
	}
}
