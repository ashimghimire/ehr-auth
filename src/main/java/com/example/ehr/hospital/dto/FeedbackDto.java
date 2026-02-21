package com.example.ehr.hospital.dto;

import lombok.Data;

@Data
public class FeedbackDto {
    private int id;
    private String feedback;
    private int caseId;
    private int patientId;
    private int facultyId;
}
