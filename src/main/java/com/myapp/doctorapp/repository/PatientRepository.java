package com.myapp.doctorapp.repository;

import com.myapp.doctorapp.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository <Patient, Long> {
}
