package com.errajy.formationmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@Entity
public class Etudiant {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    private String specialite;
    @NotNull
    private String telephone;
    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    // One Etudiant can have many Inscriptions
    @OneToMany(mappedBy = "etudiant")
    private List<Inscription> inscriptions;

}
