/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

import java.util.Scanner;

/**
 *
 * @author kerim
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Magasin magasin = new Magasin();
        magasin.ajouterProduit(new Produit(1, "Créatine", 50, 5));
        magasin.ajouterProduit(new Produit(2, "Whey Protein", 30, 20));
        magasin.ajouterProduit(new Produit(3, "Pre Workout", 49.90, 10));
        magasin.ajouterProduit(new Produit(4, "Magnesium", 20, 3));

        Client client = new Client(1, "Dupont Jean", "jean.dupont@mail.com");
        Panier panier = new Panier();

        int choix;
        do {
            afficherMenu();
            choix = lireEntier(sc, "Votre choix : ");

            switch (choix) {
                case 1:
                    magasin.afficherProduitsDisponibles();
                    break;
                case 2:
                    ajouterAuPanier(sc, magasin, panier);
                    break;
                case 3:
                    panier.afficherPanier();
                    break;
                case 4:
                    passerCommande(magasin, client, panier);
                    break;
                case 5:
                    System.out.println("Merci de votre visite, à bientôt !");
                    break;
                default:
                    System.out.println("Choix invalide, réessayez.");
            }
        } while (choix != 5);

        sc.close();
    }

    private static void afficherMenu() {
        System.out.println();
        System.out.println("--- Menu Magasin ---");
        System.out.println("1. Afficher les produits disponibles");
        System.out.println("2. Ajouter un produit au panier");
        System.out.println("3. Afficher le panier");
        System.out.println("4. Passer la commande");
        System.out.println("5. Quitter");
    }

    private static void ajouterAuPanier(Scanner sc, Magasin magasin, Panier panier) {
        System.out.print("Nom du produit : ");
        String nom = sc.nextLine();
        Produit produit = magasin.trouverProduitParNom(nom);

        if (produit == null) {
            System.out.println("Produit introuvable.");
            return;
        }

        int quantite = lireEntier(sc, "Quantité : ");
        int dejaDansPanier = panier.getQuantiteDansPanier(produit.getId());

        if (quantite <= 0) {
            System.out.println("La quantité doit être positive.");
        } else if (dejaDansPanier + quantite > produit.getQuantite()) {
            System.out.println("Stock insuffisant (disponible : "
                    + (produit.getQuantite() - dejaDansPanier) + ").");
        } else {
            // Copie du produit avec la quantité choisie (le stock du magasin reste intact)
            panier.ajouterProduit(new Produit(produit.getId(), produit.getNom(), produit.getPrix(), quantite));
            System.out.println(quantite + " x " + produit.getNom() + " ajouté(s) au panier.");
        }
    }

    private static void passerCommande(Magasin magasin, Client client, Panier panier) {
        if (panier.estVide()) {
            System.out.println("Votre panier est vide, impossible de commander.");
            return;
        }

        Commande commande = new Commande(client, panier);
        commande.afficherDetailsCommande();

        for (Produit produitCommande : commande.getProduitsCommandes()) {
            Produit enStock = magasin.trouverProduitParNom(produitCommande.getNom());
            if (enStock != null) {
                enStock.setQuantite(enStock.getQuantite() - produitCommande.getQuantite());
            }
        }

        panier.vider();
        System.out.println("Commande validée, merci !");
    }

    private static int lireEntier(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String ligne = sc.nextLine();
            try {
                return Integer.parseInt(ligne.trim());
            } catch (NumberFormatException e) {
                System.out.println("Veuillez entrer un nombre entier.");
            }
        }
    }
}
