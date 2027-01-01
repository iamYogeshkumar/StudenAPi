package com.student.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf->csrf.disable())
		
		.authorizeHttpRequests(auth -> auth
				// GET-> USER+ADMIN
				.requestMatchers(HttpMethod.GET, "/api/student/**").hasAnyRole("USER", "ADMIN")

				// POST ->ADMIN
				.requestMatchers(HttpMethod.POST, "/api/student/**").hasRole("ADMIN")

				// PUT-> ADMIN
				.requestMatchers(HttpMethod.PUT, "/api/student/**").hasRole("ADMIN")

				// PATCH -> ADMIN
				.requestMatchers(HttpMethod.PATCH, "/api/student/**").hasRole("ADMIN")

				// DELETE-> ADMIN
				.requestMatchers(HttpMethod.DELETE, "/api/student/**").hasRole("ADMIN")

				// Any other request require authentication
				.anyRequest().authenticated());

		// enable http basic authentication
		http.httpBasic(Customizer.withDefaults());
		
		return http.build();
	}

	@Bean
	public UserDetailsService detailsService() {
		UserDetails user = User.builder().username("user").password("{noop}password").roles("USER").build();

		UserDetails admin = User.builder().username("admin").password("{noop}admin").roles("ADMIN").build();

		return new InMemoryUserDetailsManager(user, admin);
	}
}
