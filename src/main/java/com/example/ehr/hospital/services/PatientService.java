package com.example.ehr.hospital.services;

import com.example.ehr.hospital.entity.Faculty;
import com.example.ehr.hospital.entity.Patient;
import com.example.ehr.hospital.repo.FacultyRepository;
import com.example.ehr.hospital.repo.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    @Autowired
    PatientRepository repository;

    public List<Patient> findAll(){
        return repository.findAll();
    }

    public List<Patient> findAllByHospitalId(Long hospitalId){
        return repository.findAllByHospital_Id(hospitalId);
    }



}
