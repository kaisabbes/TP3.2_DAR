package serverPackage;

import java.io.IOException;
import java.net.*;
import java.util.concurrent.atomic.AtomicInteger;
public class Server {
    private static final int PORT = 1234;
    private static AtomicInteger compteurClients = new AtomicInteger(0);
    private static AtomicInteger compteurOperations = new AtomicInteger(0);
    public static void main(String[] args) {
        try {
            InetAddress ipAddress = InetAddress.getLocalHost();
            InetSocketAddress serverAddress = new InetSocketAddress(ipAddress, PORT);
            ServerSocket serverSocket = new ServerSocket();
            serverSocket.bind(serverAddress);
            System.out.println("Serveur de calculatrice en écoute sur " + ipAddress.getHostAddress() + ":" + PORT);
            System.out.println("En attente de connexion des clients...\n");
            while (true) {
                Socket clientSocket = serverSocket.accept();
                int clientNumber = compteurClients.incrementAndGet();
                System.out.println("Nouveau client connecté : " + clientSocket.getRemoteSocketAddress());
                System.out.println("Client n°" + clientNumber + " connecté.\n");
                new Thread(new ClientHandler(clientSocket, clientNumber, compteurOperations)).start();
            }
        } catch (IOException e) {
            System.err.println("Erreur serveur : " + e.getMessage());
        }
    }
}