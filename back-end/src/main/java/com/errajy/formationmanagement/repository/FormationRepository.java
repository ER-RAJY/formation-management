package com.errajy.formationmanagement.repository;

import com.errajy.formationmanagement.entity.Formation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FormationRepository
        extends JpaRepository<Formation, Long> {
}