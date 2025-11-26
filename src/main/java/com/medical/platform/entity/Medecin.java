package com.medical.platform.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Table(name = "medecin")
@Data
public class Medecin {
    @Id
    private Integer id;

    public Integer getId() {
        return id;
    }

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Utilisateur utilisateur;

    public Utilisateur getUtilisateur() {return utilisateur;}

    @Column(name = "telephone", length = 20)
    private String telephone;

    public String getTelephone() {return telephone;}

    public void setTelephone(String telephone) {this.telephone = telephone;}

    @Column(name = "adresse")
    private String adresse;

    public String getAdresse() {return adresse;}

    public void setAdresse(String adresse) {this.adresse = adresse;}

    @ManyToOne
    @JoinColumn(name = "specialite_id")
    private Specialite specialite;

    public Specialite getSpecialite() {
        return specialite;
    }

    @OneToMany(mappedBy = "medecin")
    private List<SecretaireMedecin> secretaireAffectations;

    @OneToMany(mappedBy = "medecin")
    private List<Disponibilite> disponibilites;
}
