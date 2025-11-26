package com.medical.platform.controller;

import com.medical.platform.entity.Utilisateur;
import com.medical.platform.service.AuthAdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthAdminController {

    @Autowired
    private AuthAdminService authAdminService;

    @PostMapping("/admin/login")
    public ResponseEntity<?> loginAdmin(@RequestBody LoginRequest loginRequest) {
        try {
            Utilisateur admin = authAdminService.authenticateAdmin(
                    loginRequest.getNom(),
                    loginRequest.getPrenom(),
                    loginRequest.getMotDePasse()
            );

            // Réponse de succès
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Authentification admin réussie");
            response.put("admin", Map.of(
                    "id", admin.getId(),
                    "nom", admin.getNom(),
                    "prenom", admin.getPrenom(),
                    "typeUtilisateur", admin.getTypeUtilisateur()
            ));

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.badRequest().body(errorResponse);
        }
    }

    // Classe pour recevoir les données de login
    public static class LoginRequest {
        private String nom;
        private String prenom;
        private String motDePasse;

        // Getters et Setters
        public String getNom() { return nom; }
        public void setNom(String nom) { this.nom = nom; }
        public String getPrenom() { return prenom; }
        public void setPrenom(String prenom) { this.prenom = prenom; }
        public String getMotDePasse() { return motDePasse; }
        public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    }
}