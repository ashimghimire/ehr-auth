package com.example.ehr.hospital.controller;

import com.example.ehr.hospital.dto.FeedbackDto;
import com.example.ehr.hospital.dto.PatientCaseDto;
import com.example.ehr.hospital.services.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/feedback")
public class FeedBackController {

    @Autowired
    FeedbackService service;

    @PostMapping("/getByCaseId")
    public ResponseEntity<?> getById(@RequestBody FeedbackDto feedbackDto) {
        try {
            return  ResponseEntity.ok(service.findAllByCaseId(feedbackDto.getId()));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getLocalizedMessage());
        }

    }

    @PostMapping("/save")
    public ResponseEntity<?> save(@RequestBody FeedbackDto feedbackDto) {
        try {
            return  ResponseEntity.ok(service.save(feedbackDto));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(e.getLocalizedMessage());
        }

    }
}
