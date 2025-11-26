package com.medical.platform.service;

import com.medical.platform.entity.Medecin;
import com.medical.platform.entity.Secretaire;
import com.medical.platform.entity.SecretaireMedecin;
import com.medical.platform.repository.MedecinRepository;
import com.medical.platform.repository.SecretaireMedecinRepository;
import com.medical.platform.repository.SecretaireRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AdminAffectationService {

    @Autowired
    private SecretaireMedecinRepository affectationRepository;

    @Autowired
    private SecretaireRepository secretaireRepository;

    @Autowired
    private MedecinRepository medecinRepository;

    // 1. Lister toutes les affectations
    public List<SecretaireMedecin> getAllAffectations() {
        return affectationRepository.findAll();
    }

    // 2. Affecter une secrétaire à un médecin
    public SecretaireMedecin affecterSecretaireAMedecin(Integer secretaireId, Integer medecinId) {
        // Vérifier si la secrétaire existe
        Secretaire secretaire = secretaireRepository.findById(secretaireId)
                .orElseThrow(() -> new RuntimeException("Secrétaire non trouvée avec l'ID: " + secretaireId));

        // Vérifier si le médecin existe
        Medecin medecin = medecinRepository.findById(medecinId)
                .orElseThrow(() -> new RuntimeException("Médecin non trouvé avec l'ID: " + medecinId));

        // Vérifier si l'affectation existe déjà
        List<SecretaireMedecin> existingAffectations = affectationRepository.findBySecretaireIdAndMedecinId(secretaireId, medecinId);
        if (!existingAffectations.isEmpty()) {
            throw new RuntimeException("Cette affectation existe déjà");
        }

        // Créer l'affectation
        SecretaireMedecin affectation = new SecretaireMedecin();
        affectation.setSecretaire(secretaire);
        affectation.setMedecin(medecin);
        affectation.setDateAffectation(LocalDateTime.now());

        return affectationRepository.save(affectation);
    }

    // 3. Supprimer une affectation
    public void supprimerAffectation(Integer affectationId) {
        SecretaireMedecin affectation = affectationRepository.findById(affectationId)
                .orElseThrow(() -> new RuntimeException("Affectation non trouvée avec l'ID: " + affectationId));
        affectationRepository.delete(affectation);
    }

    // 4. Obtenir les médecins d'une secrétaire
    public List<SecretaireMedecin> getMedecinsBySecretaire(Integer secretaireId) {
        return affectationRepository.findBySecretaireId(secretaireId);
    }

    // 5. Obtenir les secrétaires d'un médecin
    public List<SecretaireMedecin> getSecretairesByMedecin(Integer medecinId) {
        return affectationRepository.findByMedecinId(medecinId);
    }

    // 6. Obtenir une affectation par ID
    public Optional<SecretaireMedecin> getAffectationById(Integer id) {
        return affectationRepository.findById(id);
    }
}