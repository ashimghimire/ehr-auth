package com.example.ehr.hospital.services;

import com.example.ehr.hospital.repo.HospitalRepository;
import com.example.ehr.hospital.entity.Hospital;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HospitalService {
    @Autowired
    HospitalRepository repository;

    public List<Hospital> findAll(){
        return repository.findAll();
    }
}
