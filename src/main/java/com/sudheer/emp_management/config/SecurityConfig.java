package com.sudheer.emp_management.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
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
				.cors(Customizer.withDefaults())
				.csrf(csrf -> csrf.disable())
		        .authorizeHttpRequests(auth -> auth
		        	.antMatchers("/api/users/**").permitAll()
		            .antMatchers("/api/departments/**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .antMatchers("/api/employees/**").permitAll()
		            .antMatchers("/api/documents/**").hasRole("ADMIN")
		            .antMatchers("/api/empdoc/**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .antMatchers("/api/leaves/**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .antMatchers("/api/attendance/**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .antMatchers("/api/logs**").hasAnyRole("ADMIN", "EMPLOYEE")
		            .antMatchers("/api/attendance").hasAnyRole("ADMIN", "EMPLOYEE")
		            .anyRequest().authenticated()
		        )
		        
		        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		        .addFilterBefore(jwtAuthFilter,
		                UsernamePasswordAuthenticationFilter.class)
		        .build();
	
	}
	
	
}
