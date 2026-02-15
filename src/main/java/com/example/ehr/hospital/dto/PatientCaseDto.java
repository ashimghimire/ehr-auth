package com.example.ehr.hospital.dto;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
public class PatientCaseDto {

    private Integer id;
    private String caseId;
    private String caseDetail;
    private String attachmentUrl;
    private  Integer patientId;
    private Integer facultyId;
    private Integer hospitalId;
    private Integer page=1;
    private Integer size=10;

}
