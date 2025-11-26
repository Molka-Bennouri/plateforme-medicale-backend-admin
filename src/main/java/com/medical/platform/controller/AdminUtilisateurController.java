package com.medical.platform.controller;

import com.medical.platform.entity.Utilisateur;
import com.medical.platform.service.AdminUtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin/utilisateurs")
public class AdminUtilisateurController {

    @Autowired
    private AdminUtilisateurService adminUtilisateurService;

    // GET - Liste de tous les utilisateurs
    @GetMapping
    public List<Utilisateur> getAllUtilisateurs() {
        return adminUtilisateurService.getAllUtilisateurs();
    }

    // GET - Recherche par nom
    @GetMapping("/search")
    public List<Utilisateur> searchUtilisateurs(@RequestParam String nom) {
        return adminUtilisateurService.searchUtilisateursByNom(nom);
    }

    // GET - Utilisateur par ID
    // Remplacer l'endpoint existant
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getUtilisateurById(@PathVariable Integer id) {
        try {
            Map<String, Object> utilisateur = adminUtilisateurService.getUtilisateurById(id);
            return ResponseEntity.ok(utilisateur);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /* PUT - Modifier un utilisateur
    @PutMapping("/{id}")
    public ResponseEntity<Utilisateur> updateUtilisateur(
            @PathVariable Integer id,
            @RequestBody Utilisateur utilisateurDetails) {
        try {
            Utilisateur updatedUtilisateur = adminUtilisateurService.updateUtilisateur(id, utilisateurDetails);
            return ResponseEntity.ok(updatedUtilisateur);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    } */

    // DELETE - Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUtilisateur(@PathVariable Integer id) {
        try {
            adminUtilisateurService.deleteUtilisateur(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Statistiques
    @GetMapping("/stats")
    public ResponseEntity<String> getStats() {
        long totalMedecins = adminUtilisateurService.countUtilisateursByType(Utilisateur.TypeUtilisateur.medecin);
        long totalPatients = adminUtilisateurService.countUtilisateursByType(Utilisateur.TypeUtilisateur.patient);
        long totalSecretaires = adminUtilisateurService.countUtilisateursByType(Utilisateur.TypeUtilisateur.secretaire);

        String stats = String.format("Médecins: %d, Patients: %d, Secrétaires: %d",
                totalMedecins, totalPatients, totalSecretaires);
        return ResponseEntity.ok(stats);
    }
    // Ajoutez cette méthode dans votre controller existant
    @PostMapping
    public ResponseEntity<Utilisateur> createUtilisateur(@RequestBody Utilisateur utilisateur) {
        try {
            Utilisateur newUtilisateur = adminUtilisateurService.createUtilisateur(utilisateur);
            return ResponseEntity.status(201).body(newUtilisateur); // 201 Created
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}