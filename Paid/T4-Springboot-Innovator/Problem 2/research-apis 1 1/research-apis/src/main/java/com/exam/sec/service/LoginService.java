package com.exam.sec.service;

import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.exam.sec.dto.LoginRequest;
import com.exam.sec.dto.LoginResponse;
import com.exam.sec.model.UserInfo;
import com.exam.sec.repo.UserInfoRepo;

@Service
public class 	LoginService {

	private final JwtService jwtService;

	private final UserInfoRepo userInfoRepo;

	public LoginService(JwtService jwtService, UserInfoRepo userInfoRepo) {
		this.jwtService = jwtService;
		this.userInfoRepo = userInfoRepo;
	}

	public ResponseEntity<?> login(LoginRequest loginRequest) {
		Optional<UserInfo> userOptn = userInfoRepo.findByUsername(loginRequest.getUsername());
		if (userOptn.isEmpty()) {
			return ResponseEntity.status(404).body("User does not exists");
		}
		UserInfo userDB = userOptn.get();
		if (!userDB.getPassword().equals(loginRequest.getPassword())) {
			return ResponseEntity.status(403).body("Invalid credentials");
		}
		LoginResponse loginResponse = new LoginResponse();
		loginResponse.setAccessToken(jwtService.generateToken(userDB));
		return ResponseEntity.ok(loginResponse);
	}

}
