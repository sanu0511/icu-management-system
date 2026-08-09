package com.hospital.icu.patient_service.controller;

import com.hospital.icu.patient_service.entity.Patient;
import com.hospital.icu.patient_service.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {

    private final PatientService patientService;

    @PostMapping
    public ResponseEntity<Patient> admit(@RequestBody Patient patient) {
        return ResponseEntity.ok(patientService.admitPatient(patient));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Patient> get(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.getPatient(id));
    }

    @GetMapping
    public ResponseEntity<List<Patient>> getAdmitted() {
        return ResponseEntity.ok(patientService.getAllAdmittedPatients());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Patient> update(@PathVariable Long id, @RequestBody Patient patient) {
        return ResponseEntity.ok(patientService.updatePatient(id, patient));
    }

    @PutMapping("/{id}/discharge")
    public ResponseEntity<Patient> discharge(@PathVariable Long id) {
        return ResponseEntity.ok(patientService.dischargePatient(id));
    }
}