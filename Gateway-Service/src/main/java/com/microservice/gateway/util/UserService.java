package com.microservice.gateway.util;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.microservice.gateway.model.EmployeeRegistrationRequest;
import com.microservice.gateway.repository.EmployerRegistrationRepo;


@Service
public class UserService implements UserDetailsService{

	@Autowired
	EmployerRegistrationRepo empRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Optional<EmployeeRegistrationRequest> employee = empRepository.findByUsername(username);
		if(employee.isPresent()) {
			EmployeeRegistrationRequest emp = employee.get();
			UserDetails userdetails = User.builder()
					                  .username(emp.getUsername())
					                  .password(emp.getPassword())
					                  .roles("user")
					                  .build();
			return userdetails;
		}else {
			throw new RuntimeException("No user found");
		}
	}
	
}
