package calculator;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class CalculatorTCPServer {
	public static void main(String[] args) {
		try (ServerSocket server = new ServerSocket(9090)) {

			while (true) {
				System.out.println("Server is listening on port 9090....");
				// Wait for a new client
				Socket client = server.accept();
				System.out.println("Client connected!");

				BufferedReader in = new BufferedReader(new InputStreamReader(client.getInputStream()));
				PrintWriter out = new PrintWriter(client.getOutputStream(), true);

				// Reset the previous result for each client
				double ans = 0;
				boolean hasResult = false;
				
				while (true) {

					String message = in.readLine();
					if (message == null || message.equalsIgnoreCase("exit") || message.equalsIgnoreCase("close")) {
						break;
					}

					System.out.println("Client sent: " + message);

					try {

						String[] parts = message.split(" ", -1);

						if (parts.length != 3 || message.contains("\t")) {
							throw new IllegalArgumentException("Invalid expression");
						}

						if (!parts[0].matches("(?i:ANS)|[+-]?\\d+(\\.\\d+)?") || !parts[1].matches("[+*/-]")
								|| !parts[2].matches("(?i:ANS)|[+-]?\\d+(\\.\\d+)?")) {
							throw new IllegalArgumentException("Invalid expression");
						}

						if (!hasResult && (parts[0].equalsIgnoreCase("ANS") || parts[2].equalsIgnoreCase("ANS"))) {

							out.println("Error: No previous result");
							continue;
						}

						double num1;

						if (parts[0].equalsIgnoreCase("ANS")) {
							num1 = ans;
						} else {
							num1 = Double.parseDouble(parts[0]);
						}

						String operator = parts[1];

						double num2;

						if (parts[2].equalsIgnoreCase("ANS")) {
							num2 = ans;
						} else {
							num2 = Double.parseDouble(parts[2]);
						}

						System.out.println("First number: " + num1);
						System.out.println("Operator: " + operator);
						System.out.println("Second number: " + num2);

						double result = 0;
						switch (operator) {
						case "+":
							result = num1 + num2;
							break;

						case "-":
							result = num1 - num2;
							break;

						case "/":
							if (num2 == 0) {
								throw new ArithmeticException("Division by zero");
							}
							result = num1 / num2;
							break;

						case "*":
							result = num1 * num2;
							break;

						default:
							throw new IllegalArgumentException("Invalid operator");
						}

						ans = result;
						hasResult = true;

						System.out.println("Result: " + result);
						out.println(result);

					}

					catch (IllegalArgumentException e) {
						out.println("Error: Invalid expression");
					} catch (ArithmeticException e) {
						out.println("Error: Division by zero");
					}
				}

				client.close();
				System.out.println("Client disconnected.");
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
