package com.microservice.auth.util;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final String secretKey = "fysujsgujwjiabajhijsqnjnzkznqqxhnxnxxjbkbkbvhcgxgcncmknlnlgjkk";
		
	public String generateToken(UserDetails userdetails) {
		
		List<String> roles = userdetails.getAuthorities()
		        .stream()
		        .filter(a -> a.getAuthority().startsWith("ROLE_"))
		        .map(GrantedAuthority::getAuthority)
		        .collect(Collectors.toList());
		        
		List<String> permissions = userdetails.getAuthorities()
		        .stream()
		        .filter(a -> !a.getAuthority().startsWith("ROLE_"))
		        .map(GrantedAuthority::getAuthority)
		        .collect(Collectors.toList());
		
		
		return Jwts.builder()
		    .subject(userdetails.getUsername())
		    .claim("roles",roles)
		    .claim("permissions",permissions)
		    .issuedAt(new Date())
		    .expiration(Date.from(Instant.now().plusSeconds(10000)))
		    .signWith(Keys.hmacShaKeyFor(secretKey.getBytes()))
		    .compact();
	}
	
	public String extractUserName(String token) {
		return  extractAllClaims(token).getSubject();
		 
	}
	
	public Claims extractAllClaims(String token) {
		return  Jwts.parser().verifyWith(Keys.hmacShaKeyFor(secretKey.getBytes())).build()
				 .parseSignedClaims(token).getPayload();
	}
	
	public boolean validateToken(String token , UserDetails userdetails)
	{
		if(userdetails.getUsername().equals(extractUserName(token)) && !isTokenExpired(token)){
			return true;
		}else {
			return false;
		}
	}
	
	public boolean isTokenExpired(String token) {
		return extractAllClaims(token).getExpiration().before(new Date());
	}
}
