package com.jsp.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.Entity.Doctor;
import com.jsp.Repositry.DoctorRepository;

@Service
public class DoctorService {
	@Autowired
	private DoctorRepository doctorrepository;

	public Doctor savedoctor(Doctor doctor) {

		return doctorrepository.save(doctor);
	}

}
