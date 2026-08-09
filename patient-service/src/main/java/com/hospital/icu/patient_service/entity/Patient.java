package com.hospital.icu.patient_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name	=	"patients")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String fullName;
    private Integer age;
    private String gender;
    private String diagnosis;
    private LocalDateTime admissionDate;
    private	LocalDateTime dischargeDate;
    @Enumerated(EnumType.STRING)
    private	IcuStatus icuStatus;
    private	Long bedId;
}
