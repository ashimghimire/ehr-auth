package com.example.ehr.hospital.repo;

import com.example.ehr.hospital.entity.Faculty;
import com.example.ehr.hospital.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty,Integer> {
    List<Faculty> findAllByHospital_Id(Long hospital_id);
}
