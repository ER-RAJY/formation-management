package com.errajy.formationmanagement.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Role {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id  ;

    private String roleName;

    @OneToMany(mappedBy = "role")
    private List<User> users;
  }
