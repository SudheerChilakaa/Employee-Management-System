package com.sudheer.emp_management.config;

import java.security.Key;
import java.util.Date;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.sudheer.emp_management.entity.User.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	@Value("${jwt.secret}")
	private String secretKey;
	
	private Key getSigningKey() {
		return Keys.hmacShaKeyFor(secretKey.getBytes());
	}
	 
	    public String generateToken(String username, Role role) {

	        return Jwts.builder()
	                .setSubject(username)
	                .claim("role", role.name())
	                .setIssuedAt(new Date())
	                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60*24)) // 1 day
	                .signWith(getSigningKey(), SignatureAlgorithm.HS256)
	                .compact();
	    }
	    
	    private Claims extractAllClaims(String token) {
	        return Jwts.parserBuilder()
	                .setSigningKey(getSigningKey())
	                .build()
	                .parseClaimsJws(token)
	                .getBody();
	    }
	    
	    // extract username from token
	    public String extractUsername(String token) {
//	        Claims claims = Jwts.parserBuilder()
//	                .setSigningKey(getSigningKey())
//	                .build()
//	                .parseClaimsJws(token)
//	                .getBody();
	        return extractAllClaims(token).getSubject(); // this returns "Sudheer Chilaka"
	    }
	    
	 // extract role
	    public String extractRole(String token) {
	        return extractAllClaims(token).get("role", String.class);
	    }    
	   
}
