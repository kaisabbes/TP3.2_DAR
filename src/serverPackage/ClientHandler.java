package serverPackage;

import operationPackage.Operation;
import java.io.*;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicInteger;
public class ClientHandler implements Runnable {
    private Socket clientSocket;
    private int clientNumber;
    private AtomicInteger compteurOperations;
    public ClientHandler(Socket socket, int numeroClient, AtomicInteger compteur) {
        this.clientSocket = socket;
        this.clientNumber = numeroClient;
        this.compteurOperations = compteur;
    }
    @Override
    public void run() {
        try {
            ObjectOutputStream out = new ObjectOutputStream(clientSocket.getOutputStream());
            ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream());
            System.out.println("Thread démarré pour le client n°" + clientNumber);
            while (true) {
                Object obj = in.readObject();
                if (obj == null) break;
                if (obj instanceof Operation) {
                    Operation op = (Operation) obj;
                    System.out.println("Client n°" + clientNumber + " - Opération reçue : " + op);
                    double resultat = calculer(op);
                    int totalOperations = compteurOperations.incrementAndGet();
                    System.out.println("Client n°" + clientNumber + " - Résultat : " + resultat);
                    System.out.println(">>> Nombre total d'opérations traitées : " + totalOperations + "\n");
                    out.writeObject(resultat);
                    out.flush();
                } else {
                    System.out.println("Client n°" + clientNumber + " - Objet inconnu reçu.");
                    break;
                }
            }
        } catch (EOFException e) {
            System.out.println("Client n°" + clientNumber + " s'est déconnecté.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur avec le client n°" + clientNumber + " : " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
                System.out.println("Connexion fermée pour le client n°" + clientNumber + "\n");
            } catch (IOException e) {
                System.err.println("Erreur lors de la fermeture du socket client : " + e.getMessage());
            }
        }
    }

    private double calculer(Operation op) {
        double op1 = op.getOperande1();
        double op2 = op.getOperande2();
        String operateur = op.getOperateur();
        switch (operateur) {
            case "+": return op1 + op2;
            case "-": return op1 - op2;
            case "*": return op1 * op2;
            case "/": return (op2 != 0) ? op1 / op2 : Double.NaN;
            default: return Double.NaN;
        }
    }
}