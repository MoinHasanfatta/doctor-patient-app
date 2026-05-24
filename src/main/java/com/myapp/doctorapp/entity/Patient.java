package com.myapp.doctorapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name="patients")
public class Patient {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String patientName;
    private int age;
    private String disease;
    // Getters & Setters
}
