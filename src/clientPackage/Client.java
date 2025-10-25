package clientPackage;

import operationPackage.Operation;
import java.io.*;
import java.net.*;
import java.util.Scanner;
public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("192.168.1.60",1234);
             ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
             ObjectInputStream in = new ObjectInputStream(socket.getInputStream());
             Scanner scanner = new Scanner(System.in)) {
            System.out.println("Connecté au serveur de calculatrice");
            while (true) {
                System.out.print("\nEntrez la première opérande (ou 'exit' pour quitter) : ");
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("exit")) break;
                try {
                    double op1 = Double.parseDouble(input);
                    System.out.print("Entrez l'opérateur (+, -, *, /) : ");
                    String operateur = scanner.nextLine();
                    System.out.print("Entrez la deuxième opérande : ");
                    double op2 = Double.parseDouble(scanner.nextLine());
                    Operation operation = new Operation(op1, operateur, op2);
                    out.writeObject(operation);
                    out.flush();
                    Object response = in.readObject();
                    if (response instanceof Double) {
                        double resultat = (Double) response;
                        System.out.println(">>> Résultat reçu du serveur : " + resultat);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Erreur : veuillez entrer des nombres valides.");
                }
            }
        } catch (UnknownHostException e) {
            System.err.println("Erreur : serveur introuvable à l'adresse ");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erreur côté client : " + e.getMessage());
        }
        System.out.println("Connexion fermée.");
    }
}