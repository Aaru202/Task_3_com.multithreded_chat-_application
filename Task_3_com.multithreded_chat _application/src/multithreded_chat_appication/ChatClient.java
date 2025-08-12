package multithreded_chat_appication;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ChatClient {
	private static final String SERVER_IP = "localhost";
	private static final int SERVER_PORT = 12345;

	public static void main(String[] args) {
		try (Socket socket = new Socket(SERVER_IP, SERVER_PORT);
				BufferedReader keyboard = new BufferedReader(new InputStreamReader(System.in));
				BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
				PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {

			System.out.println("Connected to chat server");

			// Thread to read messages from server
			Thread readThread = new Thread(() -> {
				String serverMsg;
				try {
					while ((serverMsg = reader.readLine()) != null) {
						System.out.println(serverMsg);
					}
				} catch (IOException e) {
					System.out.println("Connection closed.");
				}
			});

			readThread.start();

// Main thread to send user input to server
			String userInput;
			while ((userInput = keyboard.readLine()) != null) {
				writer.println(userInput);
			}

		} catch (IOException e) {
			System.out.println("Client error: " + e.getMessage());
		}
	}
}
