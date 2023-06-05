package piggy.server;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import sprites.Farmer;
import sprites.Obstacle;
import sprites.Piggy;
import sprites.Player;
/**
 * This thread is responsible for controlling the actions of the in-game player, as well as updating the player's state.  
 * @author Larry 
 *
 */
public class PiggyManager implements Runnable {

	private static final long TWO_MILLIS = TimeUnit.MILLISECONDS.toNanos(1);
	private static final long SLEEP_DURATION = TimeUnit.MILLISECONDS.toNanos(15);
	

	private int id;
	private PiggyConnection connection;

	public PiggyManager(int id, PiggyConnection connection) {
		System.out.println("MANAGER CREATED");
		this.id = id;
		this.connection = connection;
	}

	// Listen to events sent by the Piggy client in this connection
	@Override
	public void run() {
//		long endTimeNanos = System.nanoTime();
		while (PiggyServer.getCountdown() > 0) {
			if (PiggyServer.getPlayers().size() > 1) {
//				endTimeNanos += SLEEP_DURATION;
//				sleepUntil(endTimeNanos);
				try {
					Thread.sleep(15);
				} catch (InterruptedException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
	
	//			Uncomment following three lines to collect debug data on scheduling.			
	//			long end = System.nanoTime();
	//			System.out.println(
	//					" Update " + end + " " + endTimeNanos / 1_000_000 + " [" + (end - endTimeNanos) / 1_000_000 + "]");
				Player player = PiggyServer.getPlayers().get(id);
				Player other = null;
				if (id == 0) {
					other = PiggyServer.getPlayers().get(1);
				} else if (id == 1) {
					other = PiggyServer.getPlayers().get(0);
				}
				ArrayList<Obstacle> obstacles = PiggyServer.getObstacles();
				player.interactWithObstacles(obstacles);
				player.moveMouse(connection.mouseX(), connection.mouseY());
				if (connection.isPressed(KeyEvent.VK_A))
					player.walk(Player.LEFT);
				if (connection.isPressed(KeyEvent.VK_D))
					player.walk(Player.RIGHT);
				if (connection.isPressed(KeyEvent.VK_W))
					player.walk(Player.UP);
				if (connection.isPressed(KeyEvent.VK_S))
					player.walk(Player.DOWN);
				if (connection.isPressed(49)) {
	
					if (player.getCD(1) == 0) {
						player.ability1(other);
	//					player.ability1();
					}
				}
				if (connection.isPressed(50)) {
					if (player.getCD(2) == 0)
						player.ability2(other);
				}
				if (connection.isPressed(51)) {
					if (player.getCD(3) == 0)
						player.ability3(obstacles);
				}
				
				if (player instanceof Farmer) {
					PiggyServer.updateCD();
					try {
						PiggyServer.updateCountdown();
					} catch (IOException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					player.collide(other);
				}
				player.act();
	
				try {
					PiggyServer.updatePlayers();
				} catch (IOException e) {
					e.printStackTrace();
				}
				
				if (player instanceof Piggy) {
					if (player.getHealth() <= 0) {
						try {
							PiggyServer.gameOver();
							PiggyServer.makeWinner("farmer");
							return;
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				}
					
			}
		}
		if (!PiggyServer.isGameOver()) {
			try {
				PiggyServer.gameOver();
				PiggyServer.makeWinner("piggy");
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public static void sleepUntil(long endNanoTimestamp) {
		long timeLeft = endNanoTimestamp - System.nanoTime();
		boolean yielded = false;
		do {
			if (timeLeft > TWO_MILLIS) {
				try {
					Thread.sleep(1);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} else {
				Thread.yield();
				yielded = true;
			}
			timeLeft = endNanoTimestamp - System.nanoTime();
		} while (timeLeft > 0 && !yielded);
	}
}
