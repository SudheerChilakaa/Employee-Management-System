package com.sudheer.emp_management.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	@Autowired
	public JwtAuthFilter jwtAuthFilter;
	
	@Bean
	PasswordEncoder passwordEncoder() { 
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	SecurityFilterChain security(HttpSecurity http) throws Exception {
		return http
				.csrf(csrf -> csrf.disable())
		        .authorizeHttpRequests(auth -> auth
		        	.requestMatchers("/api/users/**").permitAll()
		            .requestMatchers("/api/departments/**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .requestMatchers("/api/employees/**").permitAll()
		            .requestMatchers("/api/documents/**").hasRole("ADMIN")
		            .requestMatchers("/api/empdoc/**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .requestMatchers("/api/leaves/**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .requestMatchers("/api/attendance/**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .requestMatchers("/api/logs**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .requestMatchers("/api/attendance").hasAnyRole("ADMIN", "EMPLOYEE")
		            .anyRequest().authenticated()
		        )
		        
		        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		        .addFilterBefore(jwtAuthFilter,
		                UsernamePasswordAuthenticationFilter.class)
		        .build();
	
	}
	
	
}
