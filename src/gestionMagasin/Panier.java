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
public class Panier {
    private List<Produit> produitsPanier;
    
    public Panier(){
        this.produitsPanier = new ArrayList<>();
    }
    
    public List<Produit> getProduits() {
        return produitsPanier;
    }
    
    public void ajouterProduit(Produit produit){
        produitsPanier.add(produit);
    }
    
    public void supprimerProduit(Produit produit){
        produitsPanier.remove(produit);
    }
    
    public void afficherPanier(){
        if (produitsPanier.isEmpty()) {
            System.out.println("Le panier est vide.");
            return;
        }
        for (Produit element : produitsPanier){
            element.afficherDetails();
        }
        System.out.println("Total du panier : " + calculerTotal() + " euros");
    }
    
    public double calculerTotal(){
        double total = 0;
        for (Produit element : produitsPanier){
            total = total + element.getPrix() * element.getQuantite();
        }
        return total;
    }
    
    public int getQuantiteDansPanier(int idProduit){
        int quantite = 0;
        for (Produit element : produitsPanier){
            if (element.getId() == idProduit) {
                quantite = quantite + element.getQuantite();
            }
        }
        return quantite;
    }
    
    public boolean estVide(){
        return produitsPanier.isEmpty();
    }

    public void vider(){
        produitsPanier.clear();
    }
          
}
