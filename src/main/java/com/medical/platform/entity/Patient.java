package com.medical.platform.entity;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "patient ")
@Data
public class Patient {
    @Id
    private Integer id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Utilisateur utilisateur;

    @Column(name = "date_naissance", nullable = false)
    private LocalDate dateNaissance;

    public LocalDate getDateNaissance() {return dateNaissance;}

    public void setDateNaissance(LocalDate dateNaissance) {this.dateNaissance = dateNaissance;}

    @Column(name = "telephone", length = 20)
    private String telephone;

    public String getTelephone() {return telephone;}

    public void setTelephone(String telephone) {this.telephone = telephone;}
}
