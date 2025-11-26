package com.medical.platform.service;

import com.medical.platform.entity.Utilisateur;
import com.medical.platform.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AuthAdminService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    public Utilisateur authenticateAdmin(String nom, String prenom, String motDePasse) {
        // Recherche par nom et prénom
        List<Utilisateur> utilisateurs = utilisateurRepository.findByNomAndPrenom(nom, prenom);

        if (!utilisateurs.isEmpty()) {
            Utilisateur utilisateur = utilisateurs.get(0); // Prend le premier résultat

            // Vérifier le mot de passe et le rôle admin
            if (utilisateur.getMotDePasse().equals(motDePasse) &&
                    utilisateur.getTypeUtilisateur() == Utilisateur.TypeUtilisateur.admin) {
                return utilisateur;
            }
        }
        throw new RuntimeException("Nom, prénom, mot de passe ou rôle incorrect");
    }
}