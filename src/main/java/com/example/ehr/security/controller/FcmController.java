package com.example.ehr.security.controller;

import com.example.ehr.hospital.dto.FcmDto;
import com.example.ehr.security.FCMService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/fcm")
public class FcmController {
    @Autowired
    FCMService service;

    @PostMapping(value = "/send")
    public ResponseEntity<?> save(@RequestBody FcmDto dto){
      try {
          String response = service.sendNotification(dto.getToken(), dto.getTitle(), dto.getBody());
          return ResponseEntity.ok(response);
      }catch (Exception e){
          return ResponseEntity.status(500).body("Internal Server Problem");
      }
    }
}
