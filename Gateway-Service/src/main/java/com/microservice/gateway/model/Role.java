package com.microservice.gateway.model;

import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;



@Document(collection="Roles")
public class Role {

	
	@Id	
	String id;
	String roleName;
	List<Permission> permissionLists;
	
	public Role(String id, String roleName,List<Permission> permissionLists) {
		super();
		this.id = id;
		this.permissionLists = permissionLists;
		this.roleName = roleName;
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public List<Permission> getPermissionLists() {
		return permissionLists;
	}
	public void setPermissionLists(List<Permission> permissionLists) {
		this.permissionLists = permissionLists;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}
	
	
	
}
