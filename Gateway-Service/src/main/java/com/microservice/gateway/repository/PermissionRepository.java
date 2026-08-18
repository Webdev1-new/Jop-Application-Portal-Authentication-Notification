package com.microservice.gateway.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.microservice.gateway.model.Permission;



@Repository
public interface PermissionRepository extends MongoRepository<Permission,String>{

}
