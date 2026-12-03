/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gestionMagasin;

/**
 *
 * @author kerim
 */
public class Creation {
        /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Client Lucas = new Client(451584,"Passe", "LucasTrepier@gmail.com");
        Client Louis = new Client(6848471,"Louis", "LouisEnrique@gmail.com");
        Client Loic = new Client(6875468, "Souris", "LoicGronfier@gmail.com");
        
        //Création des Produits
        Produit WheyProteinKg = new Produit(98465468,"Whey",40,5);
        Produit CreatineKg = new Produit(98465468,"CreatineMonohydrate",40,40);
        Produit PreWorkoutKg = new Produit(8451858,"PreWorkoutKg",30,100);
        
        
        Magasin FitnessPark = new Magasin();
        
        FitnessPark.ajouterProduit(WheyProteinKg);
        FitnessPark.ajouterProduit(CreatineKg);
        FitnessPark.ajouterProduit(PreWorkoutKg);
    }
}
