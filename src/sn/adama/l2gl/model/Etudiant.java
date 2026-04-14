package sn.adama.l2gl.model;
public class Etudiant {

    private String matricule;

    private  String nom;
    
    public Etudiant(String matricule,String nom){
        if (nom.isBlank() || matricule.isBlank()) {
            throw new IllegalArgumentException("Nom ou matricule Invalide");
        }
        this.matricule=matricule;
        this.nom=nom;
        
    }
    public Etudiant(String matricule){
        this(matricule,"Inconnu");
    }
    public String getMatricule(){
        return matricule;
    }
    public String getNom(){
        return nom;
    }
    public Etudiant setMatricule(String matricule){
        this.matricule=matricule;
        return (this);
    }

     public Etudiant setNom(String nom){
        this.nom=nom;
        return (this);
    }
    public void afficher() {
        System.out.println("Matricule: "+ matricule);
        System.out.println("Nom: "+ nom);
    }
}