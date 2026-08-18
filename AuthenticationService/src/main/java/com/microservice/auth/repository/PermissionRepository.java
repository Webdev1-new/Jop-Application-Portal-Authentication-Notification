package com.microservice.auth.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.microservice.auth.model.Permission;



@Repository
public interface PermissionRepository extends MongoRepository<Permission,String>{

}
