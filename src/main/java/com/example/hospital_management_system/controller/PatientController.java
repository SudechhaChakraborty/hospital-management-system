package com.example.hospital_management_system.controller;


import com.example.hospital_management_system.dto.PatientDto;
import com.example.hospital_management_system.entity.Patient;
import com.example.hospital_management_system.service.PatientService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    @Autowired
    private PatientService patientService;

    @PostMapping
    public Patient addPatient(@RequestBody PatientDto dto){

        return patientService.createPatient(dto);
    }

    @GetMapping
    public List<Patient> getAllPatients(){

        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id){

        return patientService.getPatientById(id);
    }

    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable Long id,
                                 @RequestBody PatientDto dto){

        return patientService.updatePatient(id,dto);
    }

    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id){

        return patientService.deletePatient(id);
    }
}
