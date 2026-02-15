package com.example.ehr.hospital.repo;

import com.example.ehr.hospital.entity.Hospital;
import com.example.ehr.hospital.entity.PatientCase;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientCaseRepository extends JpaRepository<PatientCase,Integer> {
    Page<PatientCase> findAllByHospital_IdAndPatient_IdAndFaculty_Id(Long hospitalId,Long patientId,Long facultyId,Pageable pageable);

    @Query(value = "SELECT COUNT(*) from patient_case where hospital_id_fk=:hospitalId",nativeQuery = true)
    Long findAllByHospital(@Param("hospitalId") Long hospitalId);

    Page<PatientCase> findAllByHospital_Id(Long hospitalId,Pageable pageable);

}
