package com.hospital.icu.patient_service.service;

import com.hospital.icu.patient_service.entity.Patient;
import com.hospital.icu.patient_service.entity.IcuStatus;
import com.hospital.icu.patient_service.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    @Override
    public Patient admitPatient(Patient patient) {
        patient.setAdmissionDate(LocalDateTime.now());
        patient.setIcuStatus(IcuStatus.ADMITTED);
        return patientRepository.save(patient);
    }

    @Override
    public Patient getPatient(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));
    }

    @Override
    public List<Patient> getAllAdmittedPatients() {
        return patientRepository.findByIcuStatus(IcuStatus.ADMITTED);
    }

    @Override
    public Patient dischargePatient(Long id) {
        Patient patient = getPatient(id);
        patient.setIcuStatus(IcuStatus.DISCHARGED);
        patient.setDischargeDate(LocalDateTime.now());
        return patientRepository.save(patient);
    }

    @Override
    public Patient updatePatient(Long id, Patient updatedPatient) {
        Patient existing = getPatient(id);
        existing.setFullName(updatedPatient.getFullName());
        existing.setAge(updatedPatient.getAge());
        existing.setDiagnosis(updatedPatient.getDiagnosis());
        return patientRepository.save(existing);
    }
}