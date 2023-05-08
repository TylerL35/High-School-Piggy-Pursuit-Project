package sprites;

import java.util.List;

import processing.core.PImage;

public class Farmer extends Player{

	public Farmer(PImage img, int x, int y, int w, int h) {
		super(img, x, y, w, h, 0, 0, 0);
		// TODO Auto-generated constructor stub
	}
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
