package screens;

/**
 * Interface with a method used for switching screens
 * 
 * @author larry
 */
public interface ScreenSwitcher {
	public static final int MENU_SCREEN = 0;
	public static final int GAME_SCREEN = 1;
	
	/**
	 * Switches the screen currently being used to another
	 * @param i the screen to be switched to
	 */
	public void switchScreen(int i);
}
