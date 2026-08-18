package com.microservice.auth.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.microservice.auth.model.EmployeeRegistrationRequest;
import com.microservice.auth.repository.EmployerRegistrationRepo;


@Service
public class Authservice {
	
	@Autowired
	EmployerRegistrationRepo employerRegistrationRepo;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	
	public String registerEmployee(EmployeeRegistrationRequest emp) {
		encryptPassword(emp);
		if(null!=employerRegistrationRepo.save(emp)) {
			return "employee saved successfully";
		}else {
		   return "Error in processing employee";
		}
	}
	
	public EmployeeRegistrationRequest encryptPassword(EmployeeRegistrationRequest emp) {
		
		emp.setPassword(passwordEncoder.encode(emp.getPassword()));
		return emp;
	}
	
	public Object getDetails(String employeeId) {
		
		Optional<EmployeeRegistrationRequest> opts = employerRegistrationRepo.findById(employeeId);
		if(opts.isPresent()) {
			return new ResponseEntity<>(opts.get(),HttpStatus.OK);
		}else {
			return new ResponseEntity<>("Nothing Found",HttpStatus.BAD_REQUEST);
		}
	}
}
