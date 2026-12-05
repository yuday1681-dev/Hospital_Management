package com.jsp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Entity.Doctor;
import com.jsp.Service.DoctorService;

@RestController
public class DoctorController {
	@Autowired
	private DoctorService doctorservice;

	@PostMapping("/doctor")
	public ResponseEntity<Doctor> savedoctor(@RequestBody Doctor doctor) {
		return ResponseEntity.ok(doctorservice.savedoctor(doctor));
	}
}
