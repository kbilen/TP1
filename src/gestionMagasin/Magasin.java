/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author kerim
 */
public class Magasin {

    private List<Produit> produits;

    public Magasin() {
        this.produits = new ArrayList<>();
    }

    public List<Produit> getProduits() {
        return produits;
    }

    public void ajouterProduit(Produit produit) {
        produits.add(produit);
    }

    public void afficherProduitsDisponibles() {
        System.out.println("--- Produits disponibles ---");
        boolean aucun = true;
        for (Produit p : produits) {
            if (p.getQuantite() > 0) {
                p.afficherDetails();
                aucun = false;
            }
        }
        if (aucun) {
            System.out.println("Aucun produit disponible.");
        }
    }
    
    public Produit trouverProduitParNom(String nom) {
        for (Produit p : produits) {
            if (p.getNom().equalsIgnoreCase(nom.trim())) {
                return p;
            }
        }
        return null;
    }
}
