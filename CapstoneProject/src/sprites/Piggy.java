package sprites;


import java.util.List;

import processing.core.PImage;

public class Piggy extends Sprite {

	public static final int PIGGY_WIDTH = 40;
	public static final int PIGGY_HEIGHT = 60;

	private double xVel, yVel;

	public Piggy(PImage img, int x, int y) {
		super(img, x, y, PIGGY_WIDTH, PIGGY_HEIGHT);
		xVel = 0;
		yVel = 0;
	}

	// METHODS 
	//TYLER LEAD ON ALL
	public void walk(int dir) {
		xVel += .5 * dir;
		
	}

	public void jump() {
		yVel -= 3;
	}

	public void act(List<Sprite> obstacles) {
		
		yVel += .3;
		
		for (Sprite s : obstacles)
		{
			if (this.intersects(s))
			{
				yVel = 0;
			}
		}
		
		x += xVel;
		y += yVel;
		
	}


}
