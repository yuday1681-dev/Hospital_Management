package com.jsp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.Entity.Receptionist;
import com.jsp.Service.ReceptionistService;

@RestController
public class ReceptionistController {
	@Autowired
	private ReceptionistService receptionistservice;
	@PostMapping("/receptionist")
	public ResponseEntity<Receptionist> savereceptionist(@RequestBody Receptionist receptionist){
		return ResponseEntity.ok(receptionistservice.saverecreptionist(receptionist));
	}
}
