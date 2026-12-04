package com.errajy.formationmanagement.repository;

import com.errajy.formationmanagement.entity.Inscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InsriptionRepository extends JpaRepository<Inscription,Long> {
}
