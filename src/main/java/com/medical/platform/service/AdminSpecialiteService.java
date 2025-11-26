package com.medical.platform.service;

import com.medical.platform.entity.Specialite;
import com.medical.platform.repository.SpecialiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class AdminSpecialiteService {

    @Autowired
    private SpecialiteRepository specialiteRepository;

    // 1. Lister toutes les spécialités
    public List<Specialite> getAllSpecialites() {
        return specialiteRepository.findAll();
    }

    // 2. Ajouter une spécialité
    public Specialite createSpecialite(Specialite specialite) {
        // Vérifier si la spécialité existe déjà
        if (specialiteRepository.existsByNom(specialite.getNom())) {
            throw new RuntimeException("Cette spécialité existe déjà");
        }
        return specialiteRepository.save(specialite);
    }

    // Modifier une spécialité
    public Specialite updateSpecialite(Integer id, Specialite specialiteDetails) {
        Specialite specialite = specialiteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Spécialité non trouvée avec l'ID: " + id));

        // Vérifier si le nouveau nom existe déjà (sauf pour la même spécialité)
        if (specialiteRepository.existsByNom(specialiteDetails.getNom()) &&
                !specialite.getNom().equals(specialiteDetails.getNom())) {
            throw new RuntimeException("Cette spécialité existe déjà");
        }

        specialite.setNom(specialiteDetails.getNom());
        return specialiteRepository.save(specialite);
    }
    // 4. Supprimer une spécialité
    public void deleteSpecialite(Integer id) {
        Specialite specialite = specialiteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Spécialité non trouvée avec l'ID: " + id));
        specialiteRepository.delete(specialite);
    }

    // 5. Rechercher une spécialité par ID
    public Optional<Specialite> getSpecialiteById(Integer id) {
        return specialiteRepository.findById(id);
    }
}