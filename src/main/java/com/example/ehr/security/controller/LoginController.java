package com.example.ehr.security.controller;

import com.example.ehr.security.model.LoginRequest;
import com.example.ehr.security.utils.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@RestController
public class LoginController {
    @Autowired
    AuthenticationManager authenticationManager;
    @Autowired
    JwtTokenProvider jwtTokenProvider;

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

       try {
           Authentication auth = authenticationManager.authenticate(
                   new UsernamePasswordAuthenticationToken(
                           req.getUsername(), req.getPassword()));
           String token= jwtTokenProvider.generateToken(
                   (UserDetails) Objects.requireNonNull(auth.getPrincipal()));
           Map<String, Object> response=new HashMap<>();
           response.put("access_token",token);
           return ResponseEntity.ok(response);
       }catch (Exception e){
           return ResponseEntity.status(403).body("Invalid Credentials");
       }
    }
}
