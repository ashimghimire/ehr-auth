package com.example.ehr.hospital.controller;

import com.example.ehr.hospital.entity.Hospital;
import com.example.ehr.hospital.entity.Patient;
import com.example.ehr.hospital.repo.PatientRepository;
import com.example.ehr.hospital.services.HospitalService;
import com.example.ehr.hospital.services.PatientService;
import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/patient")
public class PatientController {

    @Autowired
    PatientService service;

    @GetMapping(value = "/all")
    ResponseEntity<?> findAllPatient(){
        try {
            List<Patient> patientList = service.findAll();
            Map<String, Object> response = new HashMap<String, Object>();
            response.put("data", patientList);
            return ResponseEntity.ok(response);
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getLocalizedMessage());
        }
    }

    @GetMapping(value = "/{hospitalId}")
    ResponseEntity<?> findAllPatient(@PathVariable Long hospitalId){
        try {
            List<Patient> patientList = service.findAllByHospitalId(hospitalId);
            Map<String, Object> response = new HashMap<String, Object>();
            response.put("data", patientList);
            return ResponseEntity.ok(response);
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getLocalizedMessage());
        }
    }
}
