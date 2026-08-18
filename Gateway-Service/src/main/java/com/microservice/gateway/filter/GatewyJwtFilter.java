package com.microservice.gateway.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.ReactiveSecurityContextHolder;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.microservice.gateway.model.RouteValidator;
import com.microservice.gateway.util.JwtUtil;
import com.microservice.gateway.util.UserService;



@Component
public class GatewyJwtFilter extends AbstractGatewayFilterFactory<GatewyJwtFilter.Config>{

	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	UserService userService;
	
	@Autowired
	RouteValidator routeValidator;
	
	
	public GatewyJwtFilter() {
	    super(Config.class);
	}
	
	
	public GatewayFilter apply(Config config) {
		return ((exchange,chain) -> {
			
			if(routeValidator.openApiEndpoints.stream().anyMatch(ob -> ob.equalsIgnoreCase(exchange.getRequest().getURI().toString()))){
				return chain.filter(exchange);
			}else {
							
				 String authorizationHeader = exchange.getRequest().getHeaders().get("Authorization").get(0);
				 String jwtToken = null;
				 String username = null;
				 
				 if(StringUtils.hasText(authorizationHeader) && authorizationHeader.startsWith("Bearer ")) {
					 jwtToken =  authorizationHeader.substring(7);
					 username=  jwtUtil.extractUserName(jwtToken);
					 
				 }
				 
				 if(username!=null ) {
					 UserDetails user = userService.loadUserByUsername(username);
					 if(jwtUtil.validateToken(jwtToken, user)) {
						 Authentication authentication =
					                new UsernamePasswordAuthenticationToken(
					                        user,
					                        null,
					                        user.getAuthorities());
						 
						 return chain.filter(exchange)
					                .contextWrite(
					                        ReactiveSecurityContextHolder
					                                .withAuthentication(authentication)); 
					 }
				}
				 
				 exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
				    return exchange.getResponse().setComplete(); 
			}
		});	
	
}
	
	public static class Config {

    }
	
	
}
	

	

