package com.example.hospital_management_system.service;


import com.example.hospital_management_system.dto.PatientDto;
import com.example.hospital_management_system.entity.Patient;
import com.example.hospital_management_system.repository.PatientRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    private PatientRepository patientRepository;

    public Patient createPatient(PatientDto dto){

        Patient patient = new Patient();

        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setDisease(dto.getDisease());
        patient.setAddress(dto.getAddress());
        patient.setPhoneNumber(dto.getPhoneNumber());

        return patientRepository.save(patient);
    }

    public List<Patient> getAllPatients(){

        return patientRepository.findAll();
    }

    public Patient getPatientById(Long id){

        return patientRepository.findById(id)
                .orElse(null);
    }

    public Patient updatePatient(Long id,
                                 PatientDto dto){

        Patient patient =
                patientRepository.findById(id)
                        .orElse(null);

        if(patient==null){
            return null;
        }

        patient.setName(dto.getName());
        patient.setAge(dto.getAge());
        patient.setGender(dto.getGender());
        patient.setDisease(dto.getDisease());
        patient.setAddress(dto.getAddress());
        patient.setPhoneNumber(dto.getPhoneNumber());

        return patientRepository.save(patient);
    }

    public String deletePatient(Long id){

        patientRepository.deleteById(id);

        return "Patient deleted";
    }
}