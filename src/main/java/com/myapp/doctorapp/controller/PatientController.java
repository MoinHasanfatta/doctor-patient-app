package com.myapp.doctorapp.controller;

import com.myapp.doctorapp.entity.Patient;
import com.myapp.doctorapp.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    PatientRepository patientRepository;

    @GetMapping
    public List<Patient> getAll() { return patientRepository.findAll(); }

    @PostMapping
    public Patient add(@RequestBody Patient patient) { return patientRepository.save(patient); }
}