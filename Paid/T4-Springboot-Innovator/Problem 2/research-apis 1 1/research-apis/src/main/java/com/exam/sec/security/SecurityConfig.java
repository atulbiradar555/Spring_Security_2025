package com.exam.sec.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.exam.sec.filter.JwtAuthFilter;

@Configuration
public class SecurityConfig {

	private final JwtAuthFilter authFilter;

	public SecurityConfig(JwtAuthFilter authFilter) {
		this.authFilter = authFilter;
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable());
		http.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		http.addFilterBefore(authFilter, UsernamePasswordAuthenticationFilter.class);
		http.authorizeHttpRequests(httpConfig -> {
			httpConfig.requestMatchers(HttpMethod.POST, "/api/login").permitAll();
			httpConfig.requestMatchers(HttpMethod.GET, "/api/projects").permitAll();
			httpConfig.requestMatchers(HttpMethod.GET, "/api/projects/my").hasAnyAuthority("STUDENT", "PROFESSOR");
			httpConfig.requestMatchers(HttpMethod.POST, "/api/projects").hasAnyAuthority("PROFESSOR");
			httpConfig.requestMatchers(HttpMethod.POST, "/api/tasks").hasAnyAuthority("PROFESSOR");
			httpConfig.requestMatchers(HttpMethod.PUT, "/api/tasks/{taskId}/submit").hasAnyAuthority("STUDENT");
			httpConfig.requestMatchers(HttpMethod.POST, "/api/tasks/{taskId}/comments").hasAnyAuthority("STUDENT",
					"PROFESSOR");
			httpConfig.requestMatchers(HttpMethod.GET, "/api/tasks/{taskId}/comments").hasAnyAuthority("STUDENT",
					"PROFESSOR");
			httpConfig.requestMatchers(HttpMethod.GET, "/api/projects/{projectId}/tasks").hasAnyAuthority("STUDENT",
					"PROFESSOR");
			httpConfig.requestMatchers(HttpMethod.PUT, "/api/projects/{projectId}/archive")
					.hasAnyAuthority("PROFESSOR");
			httpConfig.anyRequest().authenticated();
		});
		return http.build();
	}

}
