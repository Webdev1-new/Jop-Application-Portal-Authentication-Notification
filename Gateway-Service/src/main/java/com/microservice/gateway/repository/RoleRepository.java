package com.microservice.gateway.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.microservice.gateway.model.Role;



@Repository
public interface RoleRepository extends MongoRepository<Role,String>{

	
	Role findByRoleName(String name);
}
