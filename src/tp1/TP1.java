/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tp1;

import Ex1.Personne;

/**
 *
 * @author kerim
 */
public class TP1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Personne personne1 = new Personne("Dupont", "Jean", 2004);
        Personne personne2 = new Personne("Jean",2004);
        Personne personne3 = new Personne();
        
        //System.out.println(getNom(personne1));
        System.out.println(personne1.getPrenom());
        System.out.println(personne1.getNom());
        System.out.println(personne1.getAnNaissnace());

        System.out.println(personne2.calculerAge());
        
        personne3.afficherInfos();
        personne3.mange("Kebab");
    }
    
}
