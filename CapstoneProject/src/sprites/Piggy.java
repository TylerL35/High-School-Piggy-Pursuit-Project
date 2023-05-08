package sprites;


import java.util.List;

import processing.core.PImage;

public class Piggy extends Player {

	public static final int PIGGY_WIDTH = 40;
	public static final int PIGGY_HEIGHT = 60;

	public Piggy(PImage img, int x, int y) {
		super(img, x, y, PIGGY_WIDTH, PIGGY_HEIGHT, 0, 0, 0);

	}

	// METHODS 
	//TYLER LEAD ON ALL
	public void walk(int dir) {
		setxVel(getxVel() + .5 * dir);
		
	}

	public void jump() {
		setyVel(getyVel() - 3);
	}

	public void act(List<Sprite> obstacles) {
		
		setyVel(getyVel() + .3);
		
		for (Sprite s : obstacles)
		{
			if (this.intersects(s))
			{
				setyVel(0);
			}
		}
		
		x += super.getxVel();
		y += super.getyVel();
		
	}

	@Override
	public void ability1() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void ability2() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void ability3() {
		// TODO Auto-generated method stub
		
	}


}
