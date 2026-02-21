package com.example.ehr.hospital.controller;

import com.example.ehr.hospital.dto.PatientCaseDto;
import com.example.ehr.hospital.entity.PatientCase;
import com.example.ehr.hospital.services.PatientCaseService;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.parameters.P;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping(value = "/cases")
public class PatientCaseController {

    @Autowired
    PatientCaseService service;
    @GetMapping("/filter")
    public Page<PatientCase> filterCases(

            @RequestParam  Long hospitalId,
            @RequestParam   Long patientId,
            @RequestParam Long facultyId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        return service.findAllByHospital_IdAndPatient_IdAndFaculty_Id(
                        hospitalId,
                        patientId,
                        facultyId,
                        pageable
                );
    }

    @GetMapping("/find")
    public Page<PatientCase> filterCases(

            @RequestParam  Long hospitalId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdDate").descending()
        );

        return service.findAll(
                hospitalId,
                pageable
        );
    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody  PatientCaseDto cases) {
        try {
            PatientCase aCase = service.save(cases);
            HashMap<String, Object> map = new HashMap<String, Object>();
            map.put("case",aCase);
           return  ResponseEntity.ok(map);
        } catch (Exception e) {
           return ResponseEntity.status(500).body(e.getLocalizedMessage());
        }

    }

    @PostMapping("/loadValues")
    public ResponseEntity<?> loadValues(@RequestBody  PatientCaseDto cases) {
        try {
            Map<String, Object> aCase = service.loadValues(cases);
            return  ResponseEntity.ok(aCase);
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getLocalizedMessage());
        }

    }

    @PostMapping("/getById")
    public ResponseEntity<?> getById(@RequestBody  PatientCaseDto cases) {
        try {
            return  ResponseEntity.ok(service.findByCaseId(cases.getId()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getLocalizedMessage());
        }

    }

}
