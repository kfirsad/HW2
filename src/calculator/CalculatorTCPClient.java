package calculator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class CalculatorTCPClient {
	public static void main(String[] args) {
		try {
			Socket client = new Socket("localhost", 9090);
			System.out.println("Connected to server");

			BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));

			PrintWriter out = new PrintWriter(client.getOutputStream(), true);

			Scanner scanner = new Scanner(System.in);

			while (true) {

				System.out.print("Enter expression (num op num) or 'exit' to exit: ");
				if (!scanner.hasNextLine()) {
					break;
				}

				String message = scanner.nextLine();
				out.println(message);
				if (message.equalsIgnoreCase("exit") || message.equalsIgnoreCase("close")) {
					break;
				}

				String response = in.readLine();
				if (response == null) {
					break;
				}

				System.out.println(message + " = " + response);
			}

			scanner.close();
			client.close();
			System.out.println("Disconnected from server");
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
