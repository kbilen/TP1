/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Ex1;

import java.time.LocalDate;

/**
 *
 * @author kerim
 */
public class Personne {
    
    private String nom;
    private String prenom;
    private int anNaissance;
    
    
    private static int nbInstances = 0;
    
    public Personne (String nom,String prenom,int anNaissance){
        this.nom = nom;
        this.prenom = prenom;
        this.anNaissance = anNaissance;
        nbInstances += 1;
        afficherNbPers();
    }
    
    public Personne (String prenom, int anNaissance){
        this.nom = "Inconnu";
        this.prenom= prenom;
        this.anNaissance = anNaissance;
        nbInstances += 1;
        afficherNbPers();
        
    }
    
    public Personne(){
        this("Potter","Harry",1980);
        nbInstances += 1;
        afficherNbPers();
        
    }
    
    public String getNom(){
        return this.nom;
    }
    
    public String getPrenom(){
        return this.prenom;
    }
    
    public int getAnNaissnace(){
        return this.anNaissance;
    }
    
    
    public void setNom(String nom){
        this.nom = nom;
    }
    
    public void setPrenom(String prenom){
        this.prenom = prenom;
    }
       
    public void setAnNaissance(int anNaissance){
        this.anNaissance = anNaissance;
    }
    
    public int calculerAge(){
        int anneActuelle = LocalDate.now().getYear();
        return anneActuelle - anNaissance;
    }
    
    public void afficherInfos() {
        System.out.println("Nom : " + nom);
        System.out.println("Prénom : " + prenom);
        System.out.println("Age : " + calculerAge());
    }
    
    public void mange(String aliment){
        System.out.println(nom + " " + prenom + " mange un/une " +  aliment);
    }
    
    public static void afficherNbPers(){
        System.out.println("Nombre totale de personnes créées : " + nbInstances);
    }
    
}
