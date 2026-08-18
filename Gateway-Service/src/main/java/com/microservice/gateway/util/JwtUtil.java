package com.microservice.gateway.util;
import java.time.Instant;
import java.time.LocalDate;
import java.util.Date;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	private final String secretKey = "fysujsgujwjiabajhijsqnjnzkznqqxhnxnxxjbkbkbvhcgxgcncmknlnlgjkk";
		
	public String generateToken(UserDetails userdetails) {
		return Jwts.builder()
		    .subject(userdetails.getUsername())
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
