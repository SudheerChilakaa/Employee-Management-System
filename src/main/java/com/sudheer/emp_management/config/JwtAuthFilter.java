package com.sudheer.emp_management.config;

import java.io.IOException;
import java.util.Collections;
import java.util.List;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;


@Component
public class JwtAuthFilter extends OncePerRequestFilter{

	
	@Autowired
	private JwtUtil jwtUtil;
	
	 @Override
	 protected void doFilterInternal(
	 HttpServletRequest request,
     HttpServletResponse response,
     FilterChain filterChain)

    		 throws ServletException, IOException{
		 				//		 Reads the HTTP header:
    			 String header = request.getHeader("Authorization");
    			 //    Check if header contains Bearer token
    		        if (header != null && header.startsWith("Bearer ")) {
				//  Extract token, Removes "Bearer " from header., Because "Bearer " has 7 characters.
    		            String token = header.substring(7);
						//Extract username from token stored inside JWT 
    		            String username = jwtUtil.extractUsername(token);
						//Check username exists
    		            if (username != null) {
    		            	//  Extract role from JWT and assign dynamically.
    		            	String role = jwtUtil.extractRole(token);
    		            	UsernamePasswordAuthenticationToken auth =
    		            	    new UsernamePasswordAuthenticationToken(
    		            	        username,
    		            	        null,
//    		            	        List.of(new SimpleGrantedAuthority("ROLE_" + role))
    		            	        Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role))
    		            	    		);

    		                	// Set authentication in SecurityContext
    		                SecurityContextHolder.getContext()
    		                    .setAuthentication(auth);
    		            }
    		 }
					//  Continue filter chain, Pass request to next filter or controller. 
     		        filterChain.doFilter(request, response);

	 }
}
