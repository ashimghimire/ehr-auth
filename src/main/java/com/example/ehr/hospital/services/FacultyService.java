package com.example.ehr.hospital.services;

import com.example.ehr.hospital.entity.Faculty;
import com.example.ehr.hospital.entity.Hospital;
import com.example.ehr.hospital.entity.Patient;
import com.example.ehr.hospital.repo.FacultyRepository;
import com.example.ehr.hospital.repo.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FacultyService {
    @Autowired
    FacultyRepository repository;

    public List<Faculty> findAll(){
        return repository.findAll();
    }

    public List<Faculty> findAllByHospitalId(Long hospitalId){
        return repository.findAllByHospital_Id(hospitalId);
    }
}
