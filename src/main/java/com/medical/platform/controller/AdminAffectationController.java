package com.medical.platform.controller;

import com.medical.platform.entity.SecretaireMedecin;
import com.medical.platform.service.AdminAffectationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin/affectations")
public class AdminAffectationController {

    @Autowired
    private AdminAffectationService adminAffectationService;

    // GET - Liste toutes les affectations
    @GetMapping
    public List<SecretaireMedecin> getAllAffectations() {
        return adminAffectationService.getAllAffectations();
    }

    // GET - Affectation par ID
    @GetMapping("/{id}")
    public ResponseEntity<SecretaireMedecin> getAffectationById(@PathVariable Integer id) {
        Optional<SecretaireMedecin> affectation = adminAffectationService.getAffectationById(id);
        return affectation.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Créer une affectation
    @PostMapping
    public ResponseEntity<?> affecterSecretaireAMedecin(
            @RequestParam Integer secretaireId,
            @RequestParam Integer medecinId) {
        try {
            SecretaireMedecin affectation = adminAffectationService.affecterSecretaireAMedecin(secretaireId, medecinId);
            return ResponseEntity.status(201).body(affectation);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE - Supprimer une affectation
    @DeleteMapping("/{id}")
    public ResponseEntity<?> supprimerAffectation(@PathVariable Integer id) {
        try {
            adminAffectationService.supprimerAffectation(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Médecins d'une secrétaire
    @GetMapping("/secretaire/{secretaireId}")
    public List<SecretaireMedecin> getMedecinsBySecretaire(@PathVariable Integer secretaireId) {
        return adminAffectationService.getMedecinsBySecretaire(secretaireId);
    }

    // GET - Secrétaires d'un médecin
    @GetMapping("/medecin/{medecinId}")
    public List<SecretaireMedecin> getSecretairesByMedecin(@PathVariable Integer medecinId) {
        return adminAffectationService.getSecretairesByMedecin(medecinId);
    }
}