package com.amaglesoftware.ems.controller;

import org.springframework.web.bind.annotation.RestController;

import com.amaglesoftware.ems.dto.LoginDto;
import com.amaglesoftware.ems.entity.User;
import com.amaglesoftware.ems.response.LoginResponse;
import com.amaglesoftware.ems.service.JWTService;
import com.amaglesoftware.ems.service.UserService;

import java.util.HashMap;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@CrossOrigin(origins = "http://localhost:3000", allowCredentials = "true")
@RestController
@RequestMapping("/api/employees")
public class AuthController {

	@Autowired
	private UserService userService;

	@Autowired
	private JWTService jwtService;

	@PostMapping("/auth/signup")
	public ResponseEntity<User> postMethodName(@RequestBody User user) {

		User user2 = userService.signup(user);
		return ResponseEntity.ok(user2);
	}

	@PostMapping("/auth/login")
	public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginDto loginDto) {
		
		User user = userService.loginUser(loginDto);
		String jwtToken = jwtService.generateToken(new HashMap<>(), user);
		LoginResponse loginResponse = new LoginResponse();
		loginResponse.setToken(jwtToken);
		loginResponse.setTokenExpireTime(jwtService.getExpirationTime());
		return ResponseEntity.ok(loginResponse);

	}

	@GetMapping("/auth/get")
	public ResponseEntity<List<User>> getAllUsers() {

		List<User> users = userService.getAllUsers();
		return ResponseEntity.ok(users);
	}
}