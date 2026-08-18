package com.microservice.gateway.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.microservice.gateway.repository.PermissionRepository;
import com.microservice.gateway.repository.RoleRepository;

import jakarta.annotation.PostConstruct;


public class DataInitializer {

	@Autowired
	RoleRepository repository;
	
	@Autowired
	PermissionRepository permissionRepository;
	
	
	public void seedRoleAndPermisssion() {
		
		List<Role> allDbRoles =    repository.findAll();
		repository.deleteAll(allDbRoles);
		List<Permission> permission = permissionRepository.findAll();
		permissionRepository.deleteAll(permission);
		
		
		Permission perms = new Permission(null,"POST_JOB");
		Permission permss = new Permission(null,"EDIT_JOB");
		Permission permsss = new Permission(null,"READ");
		
		permissionRepository.save(perms);
		permissionRepository.save(permss);
		permissionRepository.save(permsss);
	
		Role roles = new Role(null,"ADMIN",List.of(perms,permss,permsss));
		Role roless = new Role(null,"EMPLOYER",List.of(permss,permsss,permsss));
		Role rolesss = new Role(null,"JOBSEEKER",List.of(permsss));
		
		repository.saveAll(List.of(roles,roless,rolesss));
		
		
	}
	
}
