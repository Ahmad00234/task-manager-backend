package com.taskmanager.backend.security;

import java.security.Key;
import java.util.Date;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

public class JwtUtil {
 private static final String SECRET="mysecretkeymysecretkeymysecretkey123";
 private static final long EXPIRATION_TIME=1000*60*60;
 private static final Key key=Keys.hmacShaKeyFor(SECRET.getBytes());
 
 public static String generateToken(String email , String role) {
    return Jwts.builder()
    		.setSubject(email)
    		.claim("role", role)
    		.setIssuedAt(new Date())
    		.setExpiration(new Date(System.currentTimeMillis()+EXPIRATION_TIME))
    		.signWith(key,SignatureAlgorithm.HS256)
    		.compact();
 }
 
 public static String extractEmail(String token) {
	 
	 return Jwts.parserBuilder()
			 .setSigningKey(key)
			 .build()
			 .parseClaimsJws(token)
			 .getBody()
			 .getSubject();
	 
 }
}
