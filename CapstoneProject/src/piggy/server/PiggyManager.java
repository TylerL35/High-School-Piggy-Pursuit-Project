package piggy.server;

import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.ArrayList;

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
				Thread.sleep(15);
			} catch (InterruptedException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			ArrayList<Player> players = PiggyServer.getPlayers();
			if (connection.isPressed(KeyEvent.VK_A))
				players.get(id).walk(Player.LEFT);
			if (connection.isPressed(KeyEvent.VK_D))
				players.get(id).walk(Player.RIGHT);
			if (connection.isPressed(KeyEvent.VK_W))
				players.get(id).walk(Player.UP);
			if (connection.isPressed(KeyEvent.VK_S))
				players.get(id).walk(Player.DOWN);
			if (connection.isPressed(49)) {
				if (players.get(id).getCD(1) == 0)
					players.get(id).ability1();
			}
			if (connection.isPressed(50)) {
				if (players.get(id).getCD(2) == 0)
					players.get(id).ability2();
			}
			if (connection.isPressed(51)) {
				if (players.get(id).getCD(3) == 0)
					players.get(id).ability3();
			}
			if (connection.isPressed(32)) {
				players.get(id).dealDamage(1);
			}
			
			players.get(id).turnToward(connection.mouseX(), connection.mouseY());
			players.get(id).act();

			try {
				PiggyServer.updatePlayers();
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}
}
