package com.hospital.icu.patient_service.repository;

import com.hospital.icu.patient_service.entity.IcuStatus;
import com.hospital.icu.patient_service.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByIcuStatus(IcuStatus status);
}
