package com.errajy.formationmanagement.entity;

import jakarta.persistence.*;

@Table(name = "users")
@Entity
public class User{
@Id
@GeneratedValue(strategy = GenerationType.AUTO)
private Long id;
private String nom;
private String prenom;
private String email;
private String password;
    // Many Users can have the same Role
    @ManyToOne
    @JoinColumn(name = "role_id")
    private Role role;

    // One User can have one Formateur profile
    @OneToOne(mappedBy = "user")
    private Formateur formateur;

    // One User can have one Etudiant profile
    @OneToOne(mappedBy = "user")
    private Etudiant etudiant;
}
