package com.medical.platform.controller;

import com.medical.platform.service.AdminStatsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/stats")
public class AdminStatsController {

    @Autowired
    private AdminStatsService adminStatsService;

    // GET - Patients par médecin (classement décroissant)
    @GetMapping("/patients-par-medecin")
    public ResponseEntity<Map<String, Object>> getPatientsParMedecin() {
        return ResponseEntity.ok(adminStatsService.getPatientsParMedecin());
    }

    // GET - Classement par spécialité
    @GetMapping("/classement-specialites")
    public ResponseEntity<Map<String, Object>> getClassementParSpecialite() {
        return ResponseEntity.ok(adminStatsService.getClassementParSpecialite());
    }

    // GET - Statistiques générales
    @GetMapping("/generales")
    public ResponseEntity<Map<String, Object>> getStatsGenerales() {
        return ResponseEntity.ok(adminStatsService.getStatsGenerales());
    }
}