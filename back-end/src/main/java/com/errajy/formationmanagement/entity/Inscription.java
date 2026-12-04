package com.errajy.formationmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.Set;

@Entity
public class Inscription {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @NotNull
    private LocalDate dateInscription;
    @NotNull
    private InscriptionStatus status;


    // Many Inscriptions can belong to one Etudiant
    @ManyToOne
    @JoinColumn(name = "etudiant_id")
    private Etudiant etudiant;

    // Many Inscriptions can belong to one Formation
    @ManyToOne
    @JoinColumn(name = "formation_id")
    private Formation formation;
}
