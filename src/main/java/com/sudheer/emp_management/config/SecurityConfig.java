package com.sudheer.emp_management.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.websocket.Session;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	@Autowired
	public JwtAuthFilter jwtAuthFilter;
	
	@Bean
	public PasswordEncoder passwordEncoder() { 
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain security(HttpSecurity http) throws Exception {
		return http
		        .csrf(csrf -> csrf.disable())
		        .authorizeHttpRequests(auth -> auth
		        		.requestMatchers("/api/users/**").permitAll()
		            .requestMatchers("/api/departments/**").hasAnyRole("ADMIN","EMPLOYEE")
		            .requestMatchers(HttpMethod.POST, "/api/employees/reset-password/**").permitAll()
		            .requestMatchers("/api/employees/**").permitAll()
		            .requestMatchers("/api/documents/**").hasRole("ADMIN")
		            .requestMatchers("/api/empdoc/**").hasAnyRole("ADMIN","EMPLOYEE")
		            .requestMatchers("/api/leaves/**").hasAnyRole("EMPLOYEE","ADMIN")
		            .requestMatchers("/api/attendance/**").permitAll()
		            
		            .anyRequest().authenticated()
		        )
//		        .httpBasic(Customizer.withDefaults())
		        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		        .addFilterBefore(jwtAuthFilter,
		                UsernamePasswordAuthenticationFilter.class)
		        .build();
	
	}
	
	
}
