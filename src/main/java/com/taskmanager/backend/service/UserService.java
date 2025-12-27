package com.taskmanager.backend.service;




import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.taskmanager.backend.dto.RegisterRequest;
import com.taskmanager.backend.entity.Role;
import com.taskmanager.backend.entity.User;
import com.taskmanager.backend.repository.UserRepository;
import com.taskmanager.backend.security.JwtUtil;

@Service
public class UserService {
//	private final jwtUtil jwt;
	private final UserRepository userRepository;
	private final BCryptPasswordEncoder passwordEncoder=new BCryptPasswordEncoder();
	
	
	




	public UserService(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}

	public void register(RegisterRequest request) {
		if(userRepository.existsByEmail(request.getEmail())) {
			throw new RuntimeException("Email already exist");
		}
		
		User user=new User();
		user.setName(request.getName());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		user.setRole(Role.User);
		userRepository.save(user);
	}
	
	public String login(String email,String password) {
		User user =userRepository.findByEmail(email)
				.orElseThrow(()->new RuntimeException("User not found"));
//		BCryptPasswordEncoder encoder=new BCryptPasswordEncoder();
//		
		if(!passwordEncoder.matches(password, user.getPassword())) {
			throw new RuntimeException("Invalid credentials");
		}
		return JwtUtil.generateToken(user.getEmail(),user.getRole().name() );
	}
}
