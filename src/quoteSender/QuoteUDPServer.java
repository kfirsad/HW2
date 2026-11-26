package quoteSender;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class QuoteUDPServer {

	public static void main(String[] args) {
		try {
			DatagramSocket server = new DatagramSocket(8080);

			System.out.println("UDP Quote Server listening on port 8080...");

			String[] quotes = { "לא כל מי שמאחר איבד את הדרך.", "לפעמים הפתרון מגיע דווקא אחרי שאתה מפסיק לחפש.",
					"גם צעד קטן נחשב התקדמות.", "מה שלא הסתדר היום, יכול להסתדר מחר.",
					"יש שאלות שהתשובה להן מגיעה רק תוך כדי תנועה." };

			Random random = new Random();

			while (true) {

				byte[] buffer = new byte[1024];

				DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

				server.receive(packet);

				String message = new String(packet.getData(), 0, packet.getLength(), StandardCharsets.UTF_8);

				System.out.println("Client sent: " + message);

				if (message.equalsIgnoreCase("exit")) {
					break;
				}

				if (message.equalsIgnoreCase("GET")) {

					// Select a random quote
					int index = random.nextInt(quotes.length);
					String quote = quotes[index];

					byte[] responseData = quote.getBytes(StandardCharsets.UTF_8);

					DatagramPacket responsePacket = new DatagramPacket(responseData, responseData.length,
							packet.getAddress(), packet.getPort());

					server.send(responsePacket);

				}

			}

			server.close();
			System.out.println("Server shutting down.");

		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
