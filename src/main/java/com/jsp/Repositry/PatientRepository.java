package com.jsp.Repositry;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.Entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Integer>{

}
