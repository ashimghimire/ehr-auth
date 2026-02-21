package com.example.ehr.hospital.services;

import com.example.ehr.hospital.dto.FeedbackDto;
import com.example.ehr.hospital.entity.Faculty;
import com.example.ehr.hospital.entity.FeedBack;
import com.example.ehr.hospital.entity.Patient;
import com.example.ehr.hospital.entity.PatientCase;
import com.example.ehr.hospital.repo.FacultyRepository;
import com.example.ehr.hospital.repo.FeedBackRepository;
import com.example.ehr.hospital.repo.PatientCaseRepository;
import com.example.ehr.hospital.repo.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    FeedBackRepository repository;
    @Autowired
    PatientRepository prepository;
    @Autowired
    PatientCaseRepository pcrepository;

    @Autowired
    FacultyRepository frepository;

    public List<FeedBack> findAll(){
        return repository.findAll();
    }

    public List<FeedBack> findAllByCaseId(int caseId){
        return repository.findByCaseId(caseId);
    }

    public FeedBack save(FeedbackDto feedback){
        FeedBack feedBack1=new FeedBack();
        try{
            Patient patient=prepository.findById(feedback.getPatientId()).get();
            feedBack1.setPatient(patient);
            Faculty faculty=frepository.findById(feedback.getFacultyId()).get();
            feedBack1.setFaculty(faculty);
            PatientCase pcase=pcrepository.findById(feedback.getCaseId()).get();
            feedBack1.setPatientCase(pcase);
            feedBack1.setFeedback(feedback.getFeedback());
           return  repository.save(feedBack1);
        } catch (Exception e){
            return feedBack1;
        }
    }
}
