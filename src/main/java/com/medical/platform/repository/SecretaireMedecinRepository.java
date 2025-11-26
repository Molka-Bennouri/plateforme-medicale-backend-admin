package com.medical.platform.repository;

import com.medical.platform.entity.SecretaireMedecin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SecretaireMedecinRepository extends JpaRepository<SecretaireMedecin, Integer> {
    List<SecretaireMedecin> findAll();
    List<SecretaireMedecin> findBySecretaireId(Integer secretaireId);
    List<SecretaireMedecin> findByMedecinId(Integer medecinId);
    List<SecretaireMedecin> findBySecretaireIdAndMedecinId(Integer secretaireId, Integer medecinId);
}