package com.medical.platform.controller;

import com.medical.platform.entity.Specialite;
import com.medical.platform.service.AdminSpecialiteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin/specialites")
public class AdminSpecialiteController {

    @Autowired
    private AdminSpecialiteService adminSpecialiteService;

    // GET - Liste toutes les spécialités
    @GetMapping
    public List<Specialite> getAllSpecialites() {
        return adminSpecialiteService.getAllSpecialites();
    }

    // GET - Spécialité par ID
    @GetMapping("/{id}")
    public ResponseEntity<Specialite> getSpecialiteById(@PathVariable Integer id) {
        Optional<Specialite> specialite = adminSpecialiteService.getSpecialiteById(id);
        return specialite.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Ajouter une spécialité
    @PostMapping
    public ResponseEntity<?> createSpecialite(@RequestBody Specialite specialite) {
        try {
            Specialite newSpecialite = adminSpecialiteService.createSpecialite(specialite);
            return ResponseEntity.status(201).body(newSpecialite);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // PUT - Modifier une spécialité
    @PutMapping("/{id}")
    public ResponseEntity<?> updateSpecialite(@PathVariable Integer id, @RequestBody Specialite specialiteDetails) {
        try {
            Specialite updatedSpecialite = adminSpecialiteService.updateSpecialite(id, specialiteDetails);
            return ResponseEntity.ok(updatedSpecialite);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // DELETE - Supprimer une spécialité
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSpecialite(@PathVariable Integer id) {
        try {
            adminSpecialiteService.deleteSpecialite(id);
            return ResponseEntity.ok().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}