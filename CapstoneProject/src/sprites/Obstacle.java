package sprites;

import java.awt.geom.Point2D;
import java.util.ArrayList;

import processing.core.PApplet;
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
	
	public void draw(PApplet g) {
		super.draw(g);

		l1.draw(g);
		l2.draw(g);
		l3.draw(g);
		l4.draw(g);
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
}
