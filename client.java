import java.io.*;
import java.net.*;
import java.util.Scanner;

public class client {
    public static void main(String[] args) {
        try {
            Socket socket = new Socket("localhost", 5000);
            
            BufferedReader entree = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter sortie = new PrintWriter(socket.getOutputStream(), true);
            Scanner clavier = new Scanner(System.in);

            // Étape 1 : Recevoir le message de bienvenue automatique du serveur
            String messageBienvenue = entree.readLine();
            System.out.println(messageBienvenue);

            // Étape 2 : Boucle de communication principale
            while (true) {
                System.out.print("Moi : ");
                String texte = clavier.nextLine();

                // Ajout de la condition exit uniquement dans la boucle while du client
                if (texte.equalsIgnoreCase("exit")) {
                    System.out.println("Deconnexion demandee...");
                    sortie.println("exit"); // On prévient le serveur
                    break;
                }

                sortie.println(texte); // Envoi du message normal

                // Attente du retour du serveur
                String reponse = entree.readLine();
                System.out.println("Serveur dit : " + reponse);
            }

            // Fermetures propres
            clavier.close();
            entree.close();
            sortie.close();
            socket.close();
            System.out.println("Fermeture du client reussie.");

        } catch (Exception e) {
            System.out.println("Erreur client : " + e.getMessage());
        }
    }
}

