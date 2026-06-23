import java.io.*;
import java.net.*;
import java.util.Scanner;

public class serveur {
    public static void main(String[] args) {
        try {
            ServerSocket serveurSocket = new ServerSocket(5000);
            System.out.println("Serveur en attente sur le port 5000...");
            
            Socket socket = serveurSocket.accept();
            
            BufferedReader entree = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter sortie = new PrintWriter(socket.getOutputStream(), true);
            Scanner clavier = new Scanner(System.in);

            // Étape 1 : Envoi immédiat d'un message d'accueil au client connecté
            sortie.println("[SERVEUR] Connexion etablie avec succes ! Vous pouvez parler (ou taper 'exit').");

            // Étape 2 : Boucle d'écoute et de réponse
            while (true) {
                String msgRecu = entree.readLine();

                // Détection de l'arrêt du client
                if (msgRecu == null || msgRecu.equalsIgnoreCase("exit")) {
                    System.out.println("\nLe client a quitte la discussion.");
                    break;
                }

                System.out.println("Client dit : " + msgRecu);

                // Envoi de la réponse du serveur
                System.out.print("Moi : ");
                String reponseServeur = clavier.nextLine();
                sortie.println(reponseServeur);
            }

            // Fermetures propres
            clavier.close();
            entree.close();
            sortie.close();
            socket.close();
            serveurSocket.close();
            System.out.println("Serveur arrete proprement.");

        } catch (Exception e) {
            System.out.println("Erreur serveur : " + e.getMessage());
        }
    }

 }    