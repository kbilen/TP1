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
public class Commande {
    
    private static int compteurCommandes = 0;
    private int idCommande;
    private Client client;
    private List<Produit> produitsCommandes;
    private double total;
    
    public Commande(Client client, Panier panier){
        this.idCommande = ++compteurCommandes;
        this.client = client;
        this.produitsCommandes = new ArrayList<>(panier.getProduits());
        this.total = panier.calculerTotal();
    }
    
    public int getIdCommande() { 
        return idCommande; 
    }
    
    public Client getClient() { 
        return client; 
    }
    
    public List<Produit> getProduitsCommandes() { 
        return produitsCommandes; 
    }
    
    
    public double getTotal() { 
        return total; 
    }
    
    public void afficherDetailsCommande(){
        System.out.println("Le Id de la Commande est "+ idCommande);
        client.afficherDetails();
        System.out.println("Produits commandés :");
        for (Produit p : produitsCommandes) {
            p.afficherDetails();
        }
        System.out.println("La somme de la commande est de "+ total +" euros");
    }  
}
