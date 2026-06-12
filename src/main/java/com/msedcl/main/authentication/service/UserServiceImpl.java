package com.msedcl.main.authentication.service;

import org.springframework.stereotype.Service;

import com.msedcl.main.authentication.repository.UserRepository;
import com.msedcl.main.authentication.util.JWTUtil;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@AllArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

	public final UserRepository userRepository;
	private final JWTUtil jwtUtil;

	
	@Override
	public String validate(String username, String password) {
		boolean result = userRepository.findByUserNameAndPassword(username, password).isPresent();
		if (result)
			return jwtUtil.generateToken(username, "ADMIN");
		else
			return "Invalid USername and Password";

	}

}
