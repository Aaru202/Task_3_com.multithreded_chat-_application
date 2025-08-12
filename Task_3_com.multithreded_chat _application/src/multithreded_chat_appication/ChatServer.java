package multithreded_chat_appication;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class ChatServer {
	private static final int PORT = 12345;
	static Set<ClientHandler> clientHandlers = Collections.synchronizedSet(new HashSet<>());

	public static void main(String[] args) {
		try (ServerSocket serverSocket = new ServerSocket(PORT)) {
			while (true) {
				Socket socket = serverSocket.accept();
				System.out.println("New client connected :" + socket);
				ClientHandler clientHandler = new ClientHandler(socket);
				clientHandlers.add(clientHandler);
				new Thread(clientHandler).start();

			}
		} catch (IOException e) {
			System.out.println("Server error: " + e.getMessage());

		}
	}

//Broadcast message to all clients
	static void broadcast(String message, ClientHandler excludeClient) {
		synchronized (clientHandlers) {
			for (ClientHandler client : clientHandlers) {
				if (client != excludeClient) {
					client.sendMessage(message);
				}
			}
		}
	}
}
