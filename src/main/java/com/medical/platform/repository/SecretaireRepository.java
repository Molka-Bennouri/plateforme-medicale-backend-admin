package com.medical.platform.repository;

import com.medical.platform.entity.Secretaire;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SecretaireRepository extends JpaRepository<Secretaire, Integer> {
    List<Secretaire> findAll();
    // Méthodes spécifiques aux secrétaires si besoin
    long countBy(); // Nombre total de secrétaires
}
