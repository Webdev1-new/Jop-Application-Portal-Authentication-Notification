package com.microservice.auth.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.microservice.auth.model.EmployeeRegistrationRequest;
import com.microservice.auth.model.Permission;
import com.microservice.auth.model.Role;
import com.microservice.auth.repository.EmployerRegistrationRepo;
import com.microservice.auth.repository.RoleRepository;




@Service
public class UserService implements UserDetailsService{

	@Autowired
	EmployerRegistrationRepo empRepository;
	
	@Autowired
	RoleRepository rolesRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<EmployeeRegistrationRequest> employee = empRepository.findByUsername(username);
		if(employee.isPresent()) {
			EmployeeRegistrationRequest emp = employee.get();
			UserDetails userdetails = User.builder()
					                  .username(emp.getUsername())
					                  .password(emp.getPassword())
					                  .authorities(getAuthorities())
					                  .build();
			return userdetails;
		}else {
			throw new RuntimeException("No user found");
		}
	}
	
	public List<GrantedAuthority> getAuthorities() {		
		List<GrantedAuthority> grantedAuthorities = new ArrayList<>();		
		Role role = rolesRepository.findByRoleName("EMPLOYER");
		grantedAuthorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRoleName()));		
		for(Permission permission : role.getPermissionLists()) {
			grantedAuthorities.add(new SimpleGrantedAuthority(permission.getPermissionName()));
		}		
		return   grantedAuthorities;		
	}
	
}
