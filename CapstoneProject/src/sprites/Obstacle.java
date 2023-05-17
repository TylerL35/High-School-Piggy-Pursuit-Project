package sprites;

import java.util.ArrayList;

import processing.core.PImage;
import tyler.shapes.Line;


/**
 * The Obstacle class is a Sprite that obstructs the movement of players. Abilities may destroy or negate this class' effects. 
 * @author Tyler (Lead)
 *
 */
public class Obstacle extends Sprite{

	/**
	 * 
	 */
	private static final long serialVersionUID = -7914521924114331409L;
	private Line l1, l2, l3, l4;
	ArrayList<Line> lines;
	public Obstacle(PImage img, double x, double y, double w, double h) {
		super(img, x, y, w, h);
		lines = new ArrayList<Line>(4);
		l1 = new Line(x, y, x + w, y);
		l2 = new Line(x + w, y, x + w, y + h);
		l3 = new Line(x + w, y + h, x, y+ h);
		l4 = new Line(x, y + h, x, y);
		
		lines.add(l1);
		lines.add(l2);
		lines.add(l3);
		lines.add(l4);
	}

	public Obstacle(double x, double y, double w, double h)
	{
		super(x, y, w, h);
		lines = new ArrayList<Line>(4);
		l1 = new Line(x, y, x + w, y);
		l2 = new Line(x + w, y, x + w, y + h);
		l3 = new Line(x + w, y + h, x, y+ h);
		l4 = new Line(x, y + h, x, y);
		
		lines.add(l1);
		lines.add(l2);
		lines.add(l3);
		lines.add(l4);
	}
	
	public ArrayList<Boolean> sidesTouched(Player p)
	{
		ArrayList<Boolean> touched = new ArrayList<Boolean>(4);
		
		double l = p.getWidth() / 2.0 + p.getHeight() / 2.0;
		Line li1 = Line.makeAngleLine(p.getCenterX(), p.getCenterY(), p.getDir() + Math.atan(p.height / p.width), (int) l / 2);
		Line li2 = Line.makeAngleLine(p.getCenterX(), p.getCenterY(), p.getDir() + Math.PI / 2 + Math.atan(p.width / p.height), (int) l / 2);
		Line li3 = Line.makeAngleLine(p.getCenterX(), p.getCenterY(), p.getDir() + Math.PI + Math.atan(p.height / p.width), (int) l / 2);
		Line li4 = Line.makeAngleLine(p.getCenterX(), p.getCenterY(), p.getDir() + Math.PI * 3 / 2 + Math.atan(p.width / p.height), (int) l / 2);
		
		double px1 = li1.getX2();
		double py1 = li1.getY2();
		double px2 = li2.getX2();
		double py2 = li2.getY2();
		double px3 = li3.getX2();
		double py3 = li3.getY2();
		double px4 = li4.getX2();
		double py4 = li4.getY2();
		
		li1 = new Line(px1, py1, px2, py2);
		li2 = new Line(px2, py2, px3, py3);
		li3 = new Line(px3, py3, px4, py4);
		li4 = new Line(px4, py4, px1, py1);
		
		for (int i = 0; i < 4; i++)
		{
			if (li1.isTouching(lines.get(i)) || li2.isTouching(lines.get(i)) || li3.isTouching(lines.get(i)) || li4.isTouching(lines.get(i)))
			{
				touched.add(true);
			}
			else
			{
				touched.add(false);
			}

		}
		return touched;
	}
}
