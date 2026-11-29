package com.example.paitent_service.repository;

import com.example.paitent_service.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRepository extends JpaRepository<Patient , UUID> {
    Boolean existsByEmail(String email);
}
