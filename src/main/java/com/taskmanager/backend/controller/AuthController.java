package com.taskmanager.backend.controller;

import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmanager.backend.dto.LoginRequest;
import com.taskmanager.backend.dto.RegisterRequest;
import com.taskmanager.backend.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
	
	private final UserService userService;

	public AuthController(UserService userService) {
		super();
		this.userService = userService;
	}
	@PostMapping("/register")
	public ResponseEntity<String> register(@Valid @RequestBody RegisterRequest request){
		userService.register(request);
		return ResponseEntity.ok("User registered successsully");
	}
//	@GetMapping("/test")
//	public String test() {
//	    return "Auth controller working";
//	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody LoginRequest request){
		String token=userService.login(request.getEmail(), request.getPassword());
		return ResponseEntity.ok(token);
	}
	

}
