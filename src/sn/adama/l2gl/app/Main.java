package sn.adama.l2gl.app;

import sn.adama.l2gl.model.Etudiant;
public class Main{
    public static void main(String[] args){
        System.out.println("TD-JAVA OK FONCTIONNE");
        
        Etudiant e1 = new Etudiant("E001","Adama");
        Etudiant e2 = new Etudiant("E002"," ");
        e1.afficher();
        e2.afficher();
        

    }
}