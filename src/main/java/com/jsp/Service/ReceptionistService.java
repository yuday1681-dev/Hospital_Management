package com.jsp.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.Entity.Receptionist;
import com.jsp.Repositry.ReceptionistRepository;

@Service
public class ReceptionistService {
	@Autowired
	private ReceptionistRepository receptionistrepository;
	public Receptionist saverecreptionist(Receptionist receptionist) {
		return receptionistrepository.save(receptionist);
	}
	
}
