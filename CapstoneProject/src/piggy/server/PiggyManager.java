package piggy.server;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;

import sprites.Farmer;
import sprites.Obstacle;
import sprites.Player;

public class PiggyManager implements Runnable {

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
		while (true) {
			try {
				Thread.sleep(30);
			} catch (InterruptedException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			Player player = PiggyServer.getPlayers().get(id);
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
					if (id == 0) {
						player.ability1(PiggyServer.getPlayers().get(1));
					} else if (id == 1) {
						player.ability1(PiggyServer.getPlayers().get(0));
					}
//					player.ability1();
				}
			}
			if (connection.isPressed(50)) {
				if (player.getCD(2) == 0)
					player.ability2();
			}
			if (connection.isPressed(51)) {
				if (player.getCD(3) == 0)
					player.ability3();
			}
			if (connection.isPressed(32)) {
				player.dealDamage(1);
			}

			player.act();

			try {
				PiggyServer.updatePlayers();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}
