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

	private Line l1, l2, l3, l4;
	ArrayList<Line> Lines;
	public Obstacle(PImage img, double x, double y, double w, double h) {
		super(img, x, y, w, h);
		l1 = new Line(x, y, x + w, y);
		l2 = new Line(x + w, y, x + w, y + h);
		l3 = new Line(x + w, y + h, x, y+ h);
		l4 = new Line(x, y + h, x, y);
		
		Lines.add(l1);
		Lines.add(l2);
		Lines.add(l3);
		Lines.add(l4);
	}

	public ArrayList<Boolean> sidesTouched(Player p)
	{
		ArrayList<Boolean> touched = new ArrayList<Boolean>(4);
		Line li1 = Line.makeAngleLine(p.getX(), p.getY(), p.getDir(), (int) p.getWidth());
		Line li2 = Line.makeAngleLine(p.getX(), p.getY(), p.getDir(), (int) p.getWidth());
		Line li3 = Line.makeAngleLine(p.getX(), p.getY(), p.getDir(), (int) p.getWidth());
		Line li4 = Line.makeAngleLine(p.getX(), p.getY(), p.getDir(), (int) p.getWidth());
		for (int i = 0; i < 4; i++)
		{
			

		}
		
		return touched;
	}
}
