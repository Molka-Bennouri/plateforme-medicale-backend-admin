package com.medical.platform.service;

import com.medical.platform.entity.Medecin;
import com.medical.platform.entity.RendezVous;
import com.medical.platform.entity.Specialite;
import com.medical.platform.repository.MedecinRepository;
import com.medical.platform.repository.RendezVousRepository;
import com.medical.platform.repository.SpecialiteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AdminStatsService {

    @Autowired
    private RendezVousRepository rendezVousRepository;

    @Autowired
    private MedecinRepository medecinRepository;

    @Autowired
    private SpecialiteRepository specialiteRepository;

    // 1. Nombre de patients par médecin (rendez-vous terminés)
    public Map<String, Object> getPatientsParMedecin() {
        List<Medecin> medecins = medecinRepository.findAll();
        Map<String, Object> result = new HashMap<>();

        List<Map<String, Object>> statsMedecins = medecins.stream()
                .map(medecin -> {
                    long nbPatients = rendezVousRepository.countByMedecinIdAndStatut(medecin.getId(), RendezVous.StatutRendezVous.termine);

                    Map<String, Object> medecinStats = new HashMap<>();
                    medecinStats.put("medecinId", medecin.getId());
                    medecinStats.put("medecinNom", medecin.getUtilisateur().getNom() + " " + medecin.getUtilisateur().getPrenom());
                    medecinStats.put("specialite", medecin.getSpecialite().getNom());
                    medecinStats.put("nombrePatients", nbPatients);

                    return medecinStats;
                })
                .sorted((m1, m2) -> Long.compare((Long)m2.get("nombrePatients"), (Long)m1.get("nombrePatients")))
                .collect(Collectors.toList());

        result.put("patientsParMedecin", statsMedecins);
        return result;
    }

    // 2. Classement par spécialité (médecin avec plus/moins de patients)
    public Map<String, Object> getClassementParSpecialite() {
        List<Specialite> specialites = specialiteRepository.findAll();
        Map<String, Object> result = new HashMap<>();

        List<Map<String, Object>> classementSpecialites = specialites.stream()
                .map(specialite -> {
                    // Médecins de cette spécialité
                    List<Medecin> medecinsSpecialite = medecinRepository.findBySpecialiteId(specialite.getId());

                    List<Map<String, Object>> medecinsAvecPatients = medecinsSpecialite.stream()
                            .map(medecin -> {
                                long nbPatients = rendezVousRepository.countByMedecinIdAndStatut(medecin.getId(), RendezVous.StatutRendezVous.termine);

                                Map<String, Object> medecinInfo = new HashMap<>();
                                medecinInfo.put("medecinId", medecin.getId());
                                medecinInfo.put("medecinNom", medecin.getUtilisateur().getNom() + " " + medecin.getUtilisateur().getPrenom());
                                medecinInfo.put("nombrePatients", nbPatients);

                                return medecinInfo;
                            })
                            .sorted((m1, m2) -> Long.compare((Long)m2.get("nombrePatients"), (Long)m1.get("nombrePatients")))
                            .collect(Collectors.toList());

                    // Trouver le meilleur et moins bon médecin
                    Map<String, Object> meilleurMedecin = !medecinsAvecPatients.isEmpty() ? medecinsAvecPatients.get(0) : null;
                    Map<String, Object> moinsBonMedecin = !medecinsAvecPatients.isEmpty() ? medecinsAvecPatients.get(medecinsAvecPatients.size() - 1) : null;

                    Map<String, Object> specialiteStats = new HashMap<>();
                    specialiteStats.put("specialiteId", specialite.getId());
                    specialiteStats.put("specialiteNom", specialite.getNom());
                    specialiteStats.put("nombreMedecins", medecinsAvecPatients.size());
                    specialiteStats.put("meilleurMedecin", meilleurMedecin);
                    specialiteStats.put("moinsBonMedecin", moinsBonMedecin);
                    specialiteStats.put("classementMedecins", medecinsAvecPatients);

                    return specialiteStats;
                })
                .sorted((s1, s2) -> Integer.compare(
                        ((List<?>)s2.get("classementMedecins")).size(),
                        ((List<?>)s1.get("classementMedecins")).size()
                ))
                .collect(Collectors.toList());

        result.put("classementParSpecialite", classementSpecialites);
        return result;
    }

    // 3. Statistiques générales
    public Map<String, Object> getStatsGenerales() {
        Map<String, Object> stats = new HashMap<>();

        long totalMedecins = medecinRepository.count();
        long totalPatientsTermines = rendezVousRepository.countByStatut(RendezVous.StatutRendezVous.termine);

        stats.put("totalMedecins", totalMedecins);
        stats.put("totalRendezVousTermines", totalPatientsTermines);
        stats.put("moyennePatientsParMedecin", totalMedecins > 0 ? totalPatientsTermines / totalMedecins : 0);

        return stats;
    }
}