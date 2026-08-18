package com.microservice.gateway.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;



@Document(collection="permission")
public class Permission {

	@Id	
	String id;
	String permissionName;
	
	public Permission(String id, String permissionName) {
		super();
		this.id = id;
		this.permissionName = permissionName;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getPermissionName() {
		return permissionName;
	}

	public void setPermissionName(String permissionName) {
		this.permissionName = permissionName;
	}
	
	
}
