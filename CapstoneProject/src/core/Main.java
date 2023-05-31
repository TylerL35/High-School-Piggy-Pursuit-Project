package core;

import static data.Constant.SERVER_PORT;

import java.net.InetAddress;

import javax.swing.JOptionPane;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;

import piggy.client.PiggyClient;
import processing.core.PApplet;
import data.Constant;

/**
 * This class contains the main method.
 * 
 * @author Larry
 *
 */
public class Main {
//	private static final Option serverIpOption = Option.builder().option("s").longOpt("server").hasArg(true)
//			.required(true).desc("IP address of the Piggy server").build();
//	private static final Option serverPortOption = Option.builder().option("p").longOpt("port").hasArg(true)
//			.required(true).desc("Port number of the Piggy server").type(Integer.class).build();

	private static InetAddress serverIp = null;
	private static Integer serverPort = null;

	public static void main(String args[]) throws Exception {
		// Parse the command line arguments
//		Options options = new Options();
//		options.addOption(serverIpOption);
//		options.addOption(serverPortOption);
//		CommandLineParser parser = new DefaultParser();
//		try {
//			CommandLine line = parser.parse(options, args);
//			serverIp = InetAddress.getByName(line.getOptionValue(serverIpOption));
//			serverPort = Integer.valueOf(line.getOptionValue(serverPortOption));
//		} catch (Exception e) {
//			throw new RuntimeException("Please specify piggy server IP address and port number"
//					+ " with --server=<ip> and --port=<number> command line flags");
//		}

		String ip = JOptionPane.showInputDialog("Enter the ip address below");

		serverIp = InetAddress.getByName(ip);
		serverPort = Constant.SERVER_PORT;

		JOptionPane.showOptionDialog(null, "Farmer -- Chase after the piggy, and try to eliminate the piggy by depleting it's health\nPiggy   -- Run away from the farmer, and try to survive until the timer is up\nFarmer's Abilities  -- (1) Use a rake, and damage the piggy near you\n                                  (2) Place a pit trap that will slow the piggy when it cross over it\n                                  (3) Dash forward in the direction your mouse is pionting and gain a temporary speed boost\nPiggy's Abilities --    (1) Temporary slow down the farmer that your mouse is pointed at\n                                  (2) Temporarily turn invisible for 3 seconds\n                                  (3) Dash forward towards the direction your mouse is pointing\nPress the keyboard buttons 1, 2, 3, to use the abilities 1, 2, 3\nWASD for movement\nThe timer will be shown at the top of the map screen\nThe game will not start and you will not be able to move until both players hit the join button on the next window\nPlease give the game a moment to load when you continue to the next screen", "Instructions -- Close This window to continue", JOptionPane.DEFAULT_OPTION,
				JOptionPane.INFORMATION_MESSAGE, null, new Object[] {}, null);

		System.out.println("Connecting to server " + serverIp.getHostAddress() + ":" + serverPort);
		PiggyClient piggyClient = new PiggyClient(serverIp.getHostAddress(), serverPort);
		new Thread(piggyClient).start();
		// Ask server what role am I playing in this game.
		piggyClient.getPlayerRoleFromServer();
		System.out.println("Piggy client actor request sent");
		PApplet.runSketch(new String[] { "" }, piggyClient);
		piggyClient.windowResizable(true);
	}
}
