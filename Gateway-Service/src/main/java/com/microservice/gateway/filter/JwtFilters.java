/*package com.microservice.gateway.filter;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.microservice.gateway.model.RouteValidator;
import com.microservice.gateway.util.JwtUtil;
import com.microservice.gateway.util.UserService;

import io.micrometer.common.util.StringUtils;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilters extends OncePerRequestFilter{
		
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	UserService userService;
	
	@Autowired
	RouteValidator routeValidator;
		
	@Override
	public void doFilterInternal(HttpServletRequest httpRequest, HttpServletResponse httpResponse , FilterChain chains) throws IOException, ServletException {
		
		String path = httpRequest.getServletPath();
		if (path.startsWith("/auth/")) {
			System.out.println("Forwarding request");
			chains.doFilter(httpRequest, httpResponse);
	        return;
	    }
		 String authorizationHeader =  httpRequest.getHeader("Authorization");
		 String jwtToken = null;
		 String username = null;
		 
		 if(StringUtils.isNotEmpty(authorizationHeader) && authorizationHeader.startsWith("Bearer ")) {
			 jwtToken = authorizationHeader.substring(7);
			 username =    jwtUtil.extractUserName(jwtToken);					 
		 }else {
			 chains.doFilter(httpRequest, httpResponse);
		 }
		 
		 if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
			 UserDetails user = userService.loadUserByUsername(username);
			 if(jwtUtil.validateToken(jwtToken, user)) {
				 UsernamePasswordAuthenticationToken userNameAuthenticationFilter = 
							new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());
					userNameAuthenticationFilter.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpRequest));
					SecurityContextHolder.getContext().setAuthentication(userNameAuthenticationFilter);	
			 }else {
				 httpResponse.setStatus(HttpStatus.UNAUTHORIZED.value());
				 httpResponse.getWriter().write("Invalid JWT Token");
		         return;
			 }
		 } else {
			 httpResponse.setStatus(HttpStatus.UNAUTHORIZED.value());
			 httpResponse.getWriter().write("Invalid JWT Token");
	         return;
		 }
		 
		 chains.doFilter(httpRequest, httpResponse);
		
	}
	
	
}*/
