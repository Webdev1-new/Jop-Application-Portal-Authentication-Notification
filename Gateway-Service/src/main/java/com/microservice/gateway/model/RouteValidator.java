package com.microservice.gateway.model;

import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class RouteValidator {
	

	public final List<String> openApiEndpoints = List.of(
            "/auth/register",
            "/auth/token",
            "/eureka"
    );

	/*
	 * public Predicate<ServerHttpRequest> isSecured = request -> openApiEndpoints
	 * .stream() .noneMatch(uri -> request.getURI().getPath().contains(uri));
	 */
}
