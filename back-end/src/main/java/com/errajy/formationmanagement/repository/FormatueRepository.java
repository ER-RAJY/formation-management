package com.errajy.formationmanagement.repository;

import com.errajy.formationmanagement.entity.Formateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormatueRepository extends JpaRepository<Formateur,Long> {
}
