package multithreded_chat_appication;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class ClientHandler implements Runnable {
	private Socket socket;
	private BufferedReader reader;
	private PrintWriter writer;

	public ClientHandler(Socket socket) {
		this.socket = socket;
		try {
			reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			writer = new PrintWriter(socket.getOutputStream(), true);
		} catch (IOException e) {
			System.out.println("ClientHandler error: " + e.getMessage());
		}
	}

	@Override
	public void run() {
		try {
			writer.println("hello client !");
			String message;
			while ((message = reader.readLine()) != null) {
				System.out.println("Received: " + message);
				ChatServer.broadcast(message, this);
			}
		} catch (IOException e) {
			System.out.println("Connection closed: " + socket);
		} finally {
			try {
				socket.close();
			} catch (IOException e) {
				e.printStackTrace();
			}
			ChatServer.clientHandlers.remove(this);
		}
	}

	void sendMessage(String message) {
		writer.println(message);
	}
}
