package com.example.ehr.hospital.controller;

import com.example.ehr.hospital.services.HospitalService;
import com.example.ehr.hospital.entity.Hospital;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/hospital")
public class HospitalController {

    @Autowired
    HospitalService service;

    @GetMapping(value = "/all")
    ResponseEntity<?> findAll(){
        try {
            List<Hospital> hospitalList = service.findAll();
            Map<String, Object> response = new HashMap<String, Object>();
            response.put("data", hospitalList);
            return ResponseEntity.ok(response);
        }catch (Exception e){
            return ResponseEntity.badRequest().body(e.getLocalizedMessage());
        }
    }
}
