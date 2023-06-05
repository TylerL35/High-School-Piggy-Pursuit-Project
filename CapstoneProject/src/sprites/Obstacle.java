package sprites;

import java.util.ArrayList;

import data.Image;
import processing.core.PImage;
import tyler.shapes.Circle;
import tyler.shapes.Line;

/**
 * This represents an obstacle that obstructs the Players' movement - abilities may negate its effects. 
 * 
 * The Obstacle class extends the Sprite class and provides methods to create and interact with obstacles.
 * 
 * @author Tyler 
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

	public ArrayList<Boolean> sidesTouched(Circle c)
	{
		ArrayList<Boolean> touched = new ArrayList<Boolean>(4);
		double cDX = Math.abs(c.getX() - this.getCenterX());
	    double cDY = Math.abs(c.getY() - this.getCenterY());

	    if (cDX > (this.width/2 + c.getRad())) 
	    	return null;
	    if (cDY > (this.height/2 + c.getRad())) 
	    	return null;

	    double cornerDistanceSQ = (cDX - this.width/2) * (cDX - this.width/2)+
                (cDY - this.height/2) * (cDY - this.height/2);
	    
	    if (cDX <= (this.width/2) || cDY <= (this.height/2) || cornerDistanceSQ <= (c.getRad() * c.getRad())) 
	    {
	    	if (c.getY() < this.getCenterY() - this.height / 2)
	    		touched.add(true);
	    	else
	    		touched.add(false);
	    	
	    	if (c.getX() > this.getCenterX() + this.width / 2)
	    		touched.add(true);
	    	else
	    		touched.add(false);

	    	if (c.getY() > this.getCenterY() + this.height / 2)
	    		touched.add(true);
	    	else
	    		touched.add(false);
	    	
	    	if (c.getX() < this.getCenterX() - this.width / 2)
	    		touched.add(true);
	    	else
	    		touched.add(false);
	    }
	    else 
	    {
	    	return null;
	    }
	    
	   
	    return touched;

	    
	}

	@Override
	Image getImage() {
		// No image
		return null;
	}
}
