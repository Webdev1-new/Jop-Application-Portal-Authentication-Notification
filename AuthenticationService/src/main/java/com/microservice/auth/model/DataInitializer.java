package com.microservice.auth.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.microservice.auth.repository.PermissionRepository;
import com.microservice.auth.repository.RoleRepository;

import jakarta.annotation.PostConstruct;

@Component
public class DataInitializer {

	@Autowired
	RoleRepository repository;
	
	@Autowired
	PermissionRepository permissionRepository;
	
	@PostConstruct
	public void seedRoleAndPermisssion() {
		
		List<Role> allDbRoles =    repository.findAll();
		repository.deleteAll(allDbRoles);
		List<Permission> permission = permissionRepository.findAll();
		permissionRepository.deleteAll(permission);
				
		Permission perms = new Permission(null,"JOB_CREATE");
		Permission permss = new Permission(null,"JOB_EDIT");
		Permission permsss = new Permission(null,"JOB_VIEW");		
		permissionRepository.save(perms);
		permissionRepository.save(permss);
		permissionRepository.save(permsss);
	
		Role roles = new Role(null,"ADMIN",List.of(perms,permss,permsss));
		Role roless = new Role(null,"EMPLOYER",List.of(perms,permss));
		Role rolesss = new Role(null,"JOBSEEKER",List.of(permsss));		
		repository.saveAll(List.of(roles,roless,rolesss));
				
	}
	
}
