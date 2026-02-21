package com.example.ehr.hospital.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "faculty")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Faculty {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "faculty_id", nullable = false, unique = true)
    private String facultyId;

    @Column(name = "first_name", nullable = false)
    private String firstName;

    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Column(nullable = false)
    private String role; // Doctor, Nurse, Technician, Admin

    @Column
    private String department;

    @Column
    private String specialization;

    @Column(name = "contact_number", nullable = false, unique = true)
    private String contactNumber;

    @Column(unique = true)
    private String email;

    @Column
    private String address;

    // Many faculty members belong to one hospital
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hospital_id_fk", nullable = false)
    @JsonIgnore
    private Hospital hospital;


    @OneToMany(mappedBy = "faculty", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<PatientCase> cases = new ArrayList<>();

    @OneToMany(mappedBy = "faculty", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<FeedBack> feedBacks = new ArrayList<>();

    @Column(nullable = false)
    private boolean active = true;
}

