package org.emp.gl;

public class Etudiant {
    // Attributs (variables)
    private String nom;
    private String prenom;
    private int age;
    
    // Constructeur (pour créer un étudiant)
    public Etudiant(String nom, String prenom, int age) {
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
    }
    
    // Getters (pour lire les valeurs)
    public String getNom() {
        return nom;
    }
    
    public String getPrenom() {
        return prenom;
    }
    
    public int getAge() {
        return age;
    }
    
    // Setters (pour modifier les valeurs)
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    // Méthode pour afficher l'étudiant
    @Override
    public String toString() {
        return prenom + " " + nom + " (" + age + " ans)";
    }
}