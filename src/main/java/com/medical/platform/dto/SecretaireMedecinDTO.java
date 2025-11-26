package com.medical.platform.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class SecretaireMedecinDTO {
    private Integer id;
    private Integer secretaireId;
    private String secretaireNom;
    private String secretairePrenom;
    private String bureau;
    private Integer medecinId;
    private String medecinNom;
    private String medecinPrenom;
    private String specialite;
    private LocalDateTime dateAffectation;

    public SecretaireMedecinDTO(Integer id, Integer secretaireId, String secretaireNom, String secretairePrenom,
                                String bureau, Integer medecinId, String medecinNom, String medecinPrenom,
                                String specialite, LocalDateTime dateAffectation) {
        this.id = id;
        this.secretaireId = secretaireId;
        this.secretaireNom = secretaireNom;
        this.secretairePrenom = secretairePrenom;
        this.bureau = bureau;
        this.medecinId = medecinId;
        this.medecinNom = medecinNom;
        this.medecinPrenom = medecinPrenom;
        this.specialite = specialite;
        this.dateAffectation = dateAffectation;
    }
}