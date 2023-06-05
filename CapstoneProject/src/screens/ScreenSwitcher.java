package screens;

/**
 * The ScreenSwitcher interface provides a method for switching screens in the game.
 * 
 * @author Larry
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
