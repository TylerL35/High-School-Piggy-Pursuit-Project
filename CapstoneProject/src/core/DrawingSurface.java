//package core;
//import java.awt.Point;
//import java.util.ArrayList;
//
//import processing.core.PApplet;
//import screens.MenuScreen;
//import screens.Screen;
//import screens.ScreenSwitcher;
//import screens.MapScreen;
//
///**
// * PApplet that displays the current Screen to the user, and interprets user actions accordingly.  
// * @author Larry (Lead)
// *
// */
//public class DrawingSurface extends PApplet implements ScreenSwitcher {
//
//	public float ratioX, ratioY;
//	
//	private ArrayList<Integer> keys;
//	
//	private Screen activeScreen;
//	private ArrayList<Screen> screens;
//
//	/**
//	 * Initializes variables within drawingsurface
//	 */
//	public DrawingSurface() {
//		
//		screens = new ArrayList<Screen>();
//		
//		keys = new ArrayList<Integer>();
//		
//		
//		MenuScreen screen1 = new MenuScreen(this);
//		screens.add(screen1);
//		
//		MapScreen screen2 = new MapScreen(this);
//		screens.add(screen2);
//		
//		activeScreen = screens.get(1);
//	}
//	
//	/**
//	 * sets window size
//	 */
//	public void settings() {
//		size(800, 600);
//
//	}
//	
//	/**
//	 * initializes fields related to draw method in each screen
//	 */
//	public void setup() {
//		for (Screen s : screens)
//			s.setup();
//	}
//	
//	/**
//	 * draw method constantly being run by processing
//	 */
//	public void draw() {
//		ratioX = (float)width/activeScreen.DRAWING_WIDTH;
//		ratioY = (float)height/activeScreen.DRAWING_HEIGHT;
//
//		push();
//		
//		scale(ratioX, ratioY);
//		
//		activeScreen.draw();
//		
//		pop();
//	}
//	
//	/**
//	 * method for when key is pressed
//	 */
//	public void keyPressed() {
//		keys.add(keyCode);
//		if (key == ESC)  // This prevents a processing program from closing on escape key
//			key = 0;
//	}
//
//	/**
//	 * method for when key is released
//	 */
//	public void keyReleased() {
//		while(keys.contains(keyCode))
//			keys.remove(Integer.valueOf(keyCode));
//		
//	}
//	
//	/**
//	 * method occurs whenever a key is pressed
//	 * @param code key pressed
//	 * @return if parameter is within an arraylist of keys
//	 */
//	public boolean isPressed(Integer code) {
//		return keys.contains(code);
//	}
//	
//	/**
//	 * run when mouse is pressed
//	 */
//	public void mousePressed() {
//		activeScreen.mousePressed();
//	}
//	
//	/**
//	 * run when mouse is moved
//	 */
//	public void mouseMoved() {
//		activeScreen.mouseMoved();
//	}
//	
//	/**
//	 * run when mouse is dragged
//	 */
//	public void mouseDragged() {
//		activeScreen.mouseDragged();
//	}
//	
//	/**
//	 * run when mouse is released
//	 */
//	public void mouseReleased() {
//		activeScreen.mouseReleased();
//	}
//	
//	public Point assumedCoordinatesToActual(Point assumed) {
//		return new Point((int)(assumed.getX()*ratioX), (int)(assumed.getY()*ratioY));
//	}
//
//	public Point actualCoordinatesToAssumed(Point actual) {
//		return new Point((int)(actual.getX()/ratioX) , (int)(actual.getY()/ratioY));
//	}
//
//	@Override
//	public void switchScreen(int i) {
//		activeScreen = screens.get(i);
//	}
//
//}
