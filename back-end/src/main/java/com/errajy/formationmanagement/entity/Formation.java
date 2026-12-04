package com.errajy.formationmanagement.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

import java.util.ArrayList;

@Entity
public class Formation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String titre;
    private String description;
    private Integer capacite;

    // Many Formations can belong to one Formateur
    @ManyToOne
    @JoinColumn(name = "formateur_id")
    private Formateur formateur;

    // One Formation can have many Inscriptions
    @OneToMany(mappedBy = "formation")
    private List<Inscription> inscriptions;



}
