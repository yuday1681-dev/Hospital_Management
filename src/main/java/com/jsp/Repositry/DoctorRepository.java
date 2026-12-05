package com.jsp.Repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer>{
	  Doctor findBySpecialization(String specialization);
}
