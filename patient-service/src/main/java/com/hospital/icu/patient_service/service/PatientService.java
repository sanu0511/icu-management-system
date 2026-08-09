package com.hospital.icu.patient_service.service;

import com.hospital.icu.patient_service.entity.Patient;

import java.util.List;

public interface PatientService {

    Patient admitPatient(Patient patient);
    Patient	getPatient(Long	id);
    List<Patient> getAllAdmittedPatients();
    Patient	dischargePatient(Long	id);
    Patient	updatePatient(Long	id,	Patient	patient);
}
