package com.example.ehr.hospital.services;

import com.example.ehr.hospital.dto.PatientCaseDto;
import com.example.ehr.hospital.entity.Faculty;
import com.example.ehr.hospital.entity.Hospital;
import com.example.ehr.hospital.entity.Patient;
import com.example.ehr.hospital.entity.PatientCase;
import com.example.ehr.hospital.repo.FacultyRepository;
import com.example.ehr.hospital.repo.HospitalRepository;
import com.example.ehr.hospital.repo.PatientCaseRepository;
import com.example.ehr.hospital.repo.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class PatientCaseService {
    @Autowired
    PatientCaseRepository repository;

    @Autowired
    PatientRepository patientRepository;

    @Autowired
    HospitalRepository hospitalRepository;

    @Autowired
    FacultyRepository facultyRepository;

    public Page<PatientCase> findAll(Long hospitalId,Pageable pageable){
        return repository.findAllByHospital_Id(hospitalId,pageable);
    }

    public Page<PatientCase> findAllByHospital_IdAndPatient_IdAndFaculty_Id(Long hospitalId, Long patientId, Long facultyId, Pageable pageable){
        return repository.findAllByHospital_IdAndPatient_IdAndFaculty_Id(hospitalId,patientId,facultyId,pageable);
    }

    public PatientCase save(PatientCaseDto dto) {
        if (dto.getPatientId() == null || dto.getHospitalId() == null || dto.getFacultyId() == null) {
            throw new RuntimeException("Patient, Hospital, or Faculty ID is missing!");
        }
        PatientCase patientCase = new PatientCase();
        patientCase.setCaseId(dto.getCaseId());
        patientCase.setCaseDetail(dto.getCaseDetail());
        patientCase.setAttachmentUrl(dto.getAttachmentUrl());

        Patient patient = patientRepository.findById(dto.getPatientId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));
        Hospital hospital = hospitalRepository.findById(dto.getHospitalId())
                .orElseThrow(() -> new RuntimeException("Hospital not found"));
        Faculty faculty = facultyRepository.findById(dto.getFacultyId())
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        patientCase.setPatient(patient);
        patientCase.setHospital(hospital);
        patientCase.setFaculty(faculty);

        return repository.save(patientCase);
    }

    public Map<String, Object> loadValues(PatientCaseDto dto) {
        if (dto.getHospitalId() == null) {
            throw new RuntimeException("Patient, Hospital, or Faculty ID is missing!");
        }
        PatientCase patientCase = new PatientCase();
        patientCase.setCaseId(dto.getCaseId());
        patientCase.setCaseDetail(dto.getCaseDetail());
        patientCase.setAttachmentUrl(dto.getAttachmentUrl());
        Hospital hospital = hospitalRepository.findById(dto.getHospitalId())
                .orElseThrow(() -> new RuntimeException("Hospital not found"));
        patientCase.setHospital(hospital);

         Long count= repository.findAllByHospital(
                hospital.getId()
          );
         Map<String , Object> map=new HashMap<String,Object>();
         map.put("caseCount",count);
         return map;
    }

    public PatientCase findByCaseId(int caseId){
        try{
           Optional<PatientCase> patientCase=repository.findById(caseId);
           if(patientCase.isPresent())
               return patientCase.get();
        } catch (Exception e){
            return null;
        }
        return null;
    }

}
