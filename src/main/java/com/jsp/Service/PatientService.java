package com.jsp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.Dto.PatientRequest;
import com.jsp.Entity.Doctor;
import com.jsp.Entity.Patient;
import com.jsp.Entity.Receptionist;
import com.jsp.Repositry.DoctorRepository;
import com.jsp.Repositry.PatientRepository;
import com.jsp.Repositry.ReceptionistRepository;

@Service
public class PatientService {

	@Autowired
	private PatientRepository patientrepository;

	@Autowired
	private DoctorRepository doctorrepository;

	@Autowired
	private ReceptionistRepository receptionistrepository;

	public Patient savepatient(PatientRequest request) {

		Doctor doctor = doctorrepository.findById(request.getDoctorId())
				.orElseThrow(() -> new RuntimeException("Doctor not found"));

		Receptionist receptionist = receptionistrepository.findById(request.getReceptionistId())
				.orElseThrow(() -> new RuntimeException("Receptionist not found"));

		Patient patient = new Patient();
		patient.setName(request.getName());
		patient.setDisease(request.getDisease());
		patient.setDoctor(doctor);
		patient.setReceptionist(receptionist);

		return patientrepository.save(patient);
	}
}
