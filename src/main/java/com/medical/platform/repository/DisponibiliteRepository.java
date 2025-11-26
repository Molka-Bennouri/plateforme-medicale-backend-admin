package com.medical.platform.repository;

import com.medical.platform.entity.Disponibilite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DisponibiliteRepository extends JpaRepository<Disponibilite, Integer> {
    List<Disponibilite> findAll();
    List<Disponibilite> findByMedecinId(Integer medecinId);
}
