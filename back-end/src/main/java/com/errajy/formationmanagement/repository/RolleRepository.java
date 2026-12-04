package com.errajy.formationmanagement.repository;

import com.errajy.formationmanagement.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RolleRepository extends JpaRepository<Role,Long> {
}
