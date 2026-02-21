package com.example.ehr.hospital.repo;

import com.example.ehr.hospital.entity.Faculty;
import com.example.ehr.hospital.entity.FeedBack;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FeedBackRepository extends JpaRepository<FeedBack,Integer> {
    @Query(value = "Select * from feedback where patient_case_id_fk=:caseId",nativeQuery = true)
    List<FeedBack> findByCaseId(@Param("caseId") int caseId);
}
