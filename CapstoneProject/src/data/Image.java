package data;

import java.util.HashMap;
import java.util.Map;

import processing.core.PApplet;
import processing.core.PImage;

/**
 * This helper class retrieves the image for each sprite.
 * 
 * @author Larry
 *
 */
public class Image {
	public static final int FARMER_WIDTH = 69;
	public static final int FARMER_HEIGHT = 57;

	public static final int PIGGY_WIDTH = 69;
	public static final int PIGGY_HEIGHT = 57;

	private static Map<Actor, Image> visibleImageByActor = new HashMap<>();
	private static Map<Actor, Image> invisibleImageByActor = new HashMap<>();

	private final PImage pImage;
	private final int width;
	private final int height;

	private Image(PImage pImage, int width, int height) {
		this.pImage = pImage;
		this.width = width;
		this.height = height;
	}

	public PImage pImage() {
		return this.pImage;
	}

	public int width() {
		return this.width;
	}

	public int height() {
		return this.height;
	}

	public static Image of(Actor actor, boolean isVisible) {
		if (isVisible) {
			return visibleImageByActor.get(actor);
		} else {
			return invisibleImageByActor.get(actor);
		}
	}

	public static void loadImages(PApplet pApplet) {
		PImage farmerImage = pApplet.loadImage("img/FARMER.png");
		Image visiableFarmer = new Image(farmerImage, FARMER_WIDTH, FARMER_HEIGHT);
		visibleImageByActor.put(Actor.FARMER, visiableFarmer);
		invisibleImageByActor.put(Actor.FARMER, visiableFarmer);

		PImage piggyImage = pApplet.loadImage("img/SURPRISEPIGGY.png");
		Image visiblePiggy = new Image(piggyImage, PIGGY_WIDTH, PIGGY_HEIGHT);
		visibleImageByActor.put(Actor.PIGGY, visiblePiggy);

		PImage invisiblePiggyImage = pApplet.loadImage("img/TRANSPARENT.png");
		Image invisiblePiggy = new Image(invisiblePiggyImage, PIGGY_WIDTH, PIGGY_HEIGHT);
		invisibleImageByActor.put(Actor.PIGGY, invisiblePiggy);
	}
}