package com.medical.platform.service;

import com.medical.platform.entity.Medecin;
import com.medical.platform.entity.Patient;
import com.medical.platform.entity.Secretaire;
import com.medical.platform.entity.Utilisateur;
import com.medical.platform.repository.MedecinRepository;
import com.medical.platform.repository.PatientRepository;
import com.medical.platform.repository.SecretaireRepository;
import com.medical.platform.repository.UtilisateurRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class AdminUtilisateurService {

    @Autowired
    private UtilisateurRepository utilisateurRepository;
    @Autowired
    private MedecinRepository medecinRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private SecretaireRepository secretaireRepository;

    // 1. Afficher tous les utilisateurs
    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    // 2. Chercher utilisateur par nom
    public List<Utilisateur> searchUtilisateursByNom(String nom) {
        return utilisateurRepository.findByNomContaining(nom);
    }

    // 3. Chercher utilisateur par ID
    // Remplacer la méthode getUtilisateurById existante
    public Map<String, Object> getUtilisateurById(Integer id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'ID: " + id));

        Map<String, Object> details = new HashMap<>();

        // Informations de base
        details.put("id", utilisateur.getId());
        details.put("nom", utilisateur.getNom());
        details.put("prenom", utilisateur.getPrenom());
        details.put("motDePasse", utilisateur.getMotDePasse());
        details.put("typeUtilisateur", utilisateur.getTypeUtilisateur());

        // Informations spécifiques selon le type
        switch (utilisateur.getTypeUtilisateur()) {
            case medecin:
                Medecin medecin = medecinRepository.findById(id).orElse(null);
                if (medecin != null) {
                    details.put("telephone", medecin.getTelephone());
                    details.put("adresse", medecin.getAdresse());
                    details.put("specialite", medecin.getSpecialite());
                }
                break;

            case patient:
                Patient patient = patientRepository.findById(id).orElse(null);
                if (patient != null) {
                    details.put("dateNaissance", patient.getDateNaissance());
                    details.put("telephone", patient.getTelephone());
                }
                break;

            case secretaire:
                Secretaire secretaire = secretaireRepository.findById(id).orElse(null);
                if (secretaire != null) {
                    details.put("bureau", secretaire.getBureau());
                }
                break;

            case admin:
                details.put("role", "Administrateur système");
                break;
        }

        return details;
    }

    // Modifier un utilisateur
    public Utilisateur updateUtilisateur(Integer id, Utilisateur utilisateurDetails) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'ID: " + id));

        utilisateur.setNom(utilisateurDetails.getNom());
        utilisateur.setPrenom(utilisateurDetails.getPrenom());
        utilisateur.setMotDePasse(utilisateurDetails.getMotDePasse());
        utilisateur.setTypeUtilisateur(utilisateurDetails.getTypeUtilisateur());

        return utilisateurRepository.save(utilisateur);
    }

    // 5. Supprimer un utilisateur
    public void deleteUtilisateur(Integer id) {
        Utilisateur utilisateur = utilisateurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé avec l'ID: " + id));
        utilisateurRepository.delete(utilisateur);
    }

    // 6. Compter le nombre d'utilisateurs par type
    public long countUtilisateursByType(Utilisateur.TypeUtilisateur type) {
        return utilisateurRepository.findByTypeUtilisateur(type).size();
    }

    public Utilisateur createUtilisateur(Utilisateur utilisateur) {
        return utilisateurRepository.save(utilisateur);
    }
}