package com.jsp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Dto.PatientRequest;
import com.jsp.Entity.Patient;
import com.jsp.Service.PatientService;

@RestController
public class PatientController {

    @Autowired
    private PatientService patientservice;

    @PostMapping("/patient")
    public ResponseEntity<Patient> savepatient(@RequestBody PatientRequest request) {
        return ResponseEntity.ok(patientservice.savepatient(request));
    }
}
