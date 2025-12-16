package com.TaskManagement.Service;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.TaskManagement.DTO.AuthResponseDTO;
import com.TaskManagement.DTO.LoginRequestDTO;
import com.TaskManagement.DTO.RegisterRequestDTO;
import com.TaskManagement.security.JWTTokenUtil;
import com.TaskManagementProject.Entity.UserAuthentication;
import com.TaskManagementProject.Repository.UserAuthenticationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserAuthenticationService {
	@Autowired
	private UserAuthenticationRepository userAuthenticationRepository;
	@Autowired
	private PasswordEncoder passwordEncoder;
	@Autowired
	private AuthenticationManager authenticationManager;
	@Autowired
	private JWTTokenUtil jwtUtil;
	public String register(RegisterRequestDTO register) {
		if(userAuthenticationRepository.findByUserOfficialEmail(register.userOfficialEmail).isPresent()) {
			throw new RuntimeException("User already exists");
		}
		UserAuthentication user=new UserAuthentication();
		user.setUserName(register.userName);
		user.setUserOfficialEmail(register.userOfficialEmail);
		user.setPassword(passwordEncoder.encode(register.password));
		user.setRole(register.role);
		userAuthenticationRepository.save(user);
		
		return "User registered successfully";
		
	}
	public AuthResponseDTO login(LoginRequestDTO login) {
		Authentication authentication= authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(login.userOfficialEmail,login.password));
		SecurityContextHolder.getContext().setAuthentication(authentication);
		String tokenString = jwtUtil.generateToken(authentication);
		return AuthResponseDTO.builder().
	}

}
