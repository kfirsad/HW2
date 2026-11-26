package quoteSender;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class QuoteUDPClient {

	public static void main(String[] args) {
		try {
			DatagramSocket client = new DatagramSocket();

			InetAddress address = InetAddress.getByName("localhost");

			Scanner scanner = new Scanner(System.in);

			while (true) {

				System.out.print("Enter GET for quote or exit to quit: ");

				if (!scanner.hasNextLine()) {
					break;
				}

				String message = scanner.nextLine().trim();

				if (!message.equalsIgnoreCase("GET") && !message.equalsIgnoreCase("exit")) {
					System.out.println("Invalid command");
					continue;
				}

				byte[] data = message.getBytes(StandardCharsets.UTF_8);

				DatagramPacket packet = new DatagramPacket(data, data.length, address, 8080);

				client.send(packet);

				if (message.equalsIgnoreCase("exit")) {
					break;
				}

				byte[] responseBuffer = new byte[1024];

				DatagramPacket responsePacket = new DatagramPacket(responseBuffer, responseBuffer.length);

				client.receive(responsePacket);

				String quote = new String(responsePacket.getData(), 0, responsePacket.getLength(),
						StandardCharsets.UTF_8);

				System.out.println("Quote received: " + quote);

				System.out.println();
			}

			scanner.close();
			client.close();

			System.out.println("Client finished.");

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
