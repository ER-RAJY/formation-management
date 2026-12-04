package com.errajy.formationmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
public class Formateur {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    private String numeroEtudiant;
    @NotNull
    private String telephone;
    // One Formateur belongs to one User
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    // One Formateur can teach many Formations
    @OneToMany(mappedBy = "formateur")
    private List<Formation> formations;
}
