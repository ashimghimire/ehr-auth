package com.example.ehr.hospital.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "feedback")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedBack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "feedback")
    private String feedback;

    // Many faculty members belong to one hospital
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id_fk", nullable = false)
    @JsonIgnore
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "faculty_id_fk", nullable = false)
    private Faculty faculty;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_case_id_fk", nullable = false)
    @JsonIgnore
    private PatientCase patientCase;

}


