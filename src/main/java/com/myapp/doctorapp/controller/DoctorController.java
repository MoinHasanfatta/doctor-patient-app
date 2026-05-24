package com.myapp.doctorapp.controller;

import com.myapp.doctorapp.entity.Doctor;
import com.myapp.doctorapp.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    @Autowired
    DoctorRepository doctorRepository;

    @GetMapping
    public List<Doctor> getAll() { return doctorRepository.findAll(); }

    @PostMapping
    public Doctor add(@RequestBody Doctor doctor) { return doctorRepository.save(doctor); }
}