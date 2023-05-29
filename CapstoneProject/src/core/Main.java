package core;

import java.net.InetAddress;

import javax.swing.JOptionPane;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;

import piggy.client.PiggyClient;
import processing.core.PApplet;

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
		String port = JOptionPane.showInputDialog("Enter the port number below");
		
		serverIp = InetAddress.getByName(ip);
		serverPort = Integer.valueOf(port);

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
