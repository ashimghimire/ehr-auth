package com.example.ehr.hospital.repo;

import com.example.ehr.hospital.entity.Hospital;
import com.example.ehr.hospital.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Integer> {
    List<Patient> findAllByHospital_Id(Long hospital_id);
}
