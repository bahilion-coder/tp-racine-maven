package org.emp.gl;

import java.util.ArrayList;
import java.util.List;

public class GestionnaireEtudiant {
    // Liste pour stocker les étudiants
    private List<Etudiant> etudiants = new ArrayList<>();
    
    // 1. Ajouter un étudiant
    public void ajouterEtudiant(Etudiant etudiant) {
        etudiants.add(etudiant);
        System.out.println("✅ Étudiant ajouté : " + etudiant);
    }
    
    // 2. Rechercher un étudiant par nom
    public Etudiant chercherEtudiant(String nom) {
        for (Etudiant e : etudiants) {
            if (e.getNom().equalsIgnoreCase(nom)) {
                return e;  // Trouvé !
            }
        }
        return null;  // Non trouvé
    }
    
    // 3. Afficher tous les étudiants
    public void afficherTousLesEtudiants() {
        System.out.println("=== LISTE DES ÉTUDIANTS ===");
        if (etudiants.isEmpty()) {
            System.out.println("Aucun étudiant enregistré.");
        } else {
            for (int i = 0; i < etudiants.size(); i++) {
                System.out.println((i+1) + ". " + etudiants.get(i));
            }
        }
        System.out.println("==========================");
    }
    
    // 4. Compter les étudiants
    public int nombreEtudiants() {
        return etudiants.size();
    }
    
    // 5. Supprimer un étudiant
    public boolean supprimerEtudiant(String nom) {
        Etudiant aSupprimer = chercherEtudiant(nom);
        if (aSupprimer != null) {
            etudiants.remove(aSupprimer);
            System.out.println("❌ Étudiant supprimé : " + nom);
            return true;
        }
        System.out.println("⚠️  Étudiant non trouvé : " + nom);
        return false;
    }
}