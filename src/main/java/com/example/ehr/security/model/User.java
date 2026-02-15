package com.example.ehr.security.model;

import com.example.ehr.hospital.entity.Hospital;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "user")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(unique = true)
    private int id;
    @Column(unique = true, nullable = false,name = "username")
    private String username;
    @Column(unique = true, nullable = false,name = "password")
    private String password;
    @Column(unique = true, nullable = false,name = "mobile")
    private String mobile;

    @OneToMany(
            mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<Hospital> hospitals = new ArrayList<>();

}
