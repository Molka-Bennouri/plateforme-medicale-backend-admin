package com.medical.platform.repository;

import com.medical.platform.entity.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface UtilisateurRepository extends JpaRepository<Utilisateur, Integer> {
    Optional<Utilisateur> findByNom(String nom);
    List<Utilisateur> findByNomContaining(String nom); // Pour la recherche
    List<Utilisateur> findByTypeUtilisateur(Utilisateur.TypeUtilisateur type);
    List<Utilisateur> findByNomAndPrenom(String nom, String prenom);
}