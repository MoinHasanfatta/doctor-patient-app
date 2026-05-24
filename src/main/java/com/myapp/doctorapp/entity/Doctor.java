package com.myapp.doctorapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name="doctors")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String doctorName;
    private String specialization;
    private String email;
    // Getters & Setters
    // Getters
    public Long getId() { return id; }
    public String getDoctorName() { return doctorName; }
    public String getSpecialization() { return specialization; }
    public String getEmail() { return email; }

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public void setEmail(String email) { this.email = email; }
}