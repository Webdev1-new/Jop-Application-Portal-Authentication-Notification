package com.microservice.auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.microservice.auth.model.EmployeeRegistrationRequest;
import com.microservice.auth.model.LoginRequest;
import com.microservice.auth.service.Authservice;
import com.microservice.auth.service.UserService;
import com.microservice.auth.util.JwtUtil;




@RestController
public class AuthenticationController {

	 @Autowired
	 JwtUtil jwtUtil;
	 
	 @Autowired
	 UserService userService;
	 
	 @Autowired
	 AuthenticationManager authenticationManager;
	 
	 @Autowired
	 Authservice authService;
	
	 @PostMapping(value="/auth/signin")	
	 public Object signIn(@RequestBody LoginRequest loginRequest) {
		   		   
		  try {
				 authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(loginRequest.getUsername(),loginRequest.getPassword())); 
			 }catch(Exception ex) {
				 System.out.println("Exception while authenticating user: "+ ex.getMessage());
				 return new ResponseEntity<>("Invalid username or password",HttpStatus.UNAUTHORIZED);
			 }
			 UserDetails userDetails = userService.loadUserByUsername(loginRequest.getUsername());
			 String jwtToken = jwtUtil.generateToken(userDetails);
			 return new ResponseEntity<>(jwtToken,HttpStatus.UNAUTHORIZED);
	  }
	   
	  @PostMapping(value="/auth/register")
	  public void registerEmployer(@RequestBody EmployeeRegistrationRequest employeeRegistrationRequest) {
		  
		  System.out.println("Authentication service registration");
		   try {
			   authService.registerEmployee(employeeRegistrationRequest); 
		   }catch(Exception ex) {
			   throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,ex.getMessage());
		   }
	  }
}
