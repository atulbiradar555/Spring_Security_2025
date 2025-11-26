package com.exam.sec.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.exam.sec.repo.UserInfoRepo;

@Configuration
@SuppressWarnings("deprecation")
public class AppConfig {

	@Bean
	UserDetailsService userDetailsService(UserInfoRepo userInfoRepo) {
		return username -> userInfoRepo.findByUsername(username)
				.orElseThrow(() -> new UsernameNotFoundException("User not found!"));
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return NoOpPasswordEncoder.getInstance();
	}

}
