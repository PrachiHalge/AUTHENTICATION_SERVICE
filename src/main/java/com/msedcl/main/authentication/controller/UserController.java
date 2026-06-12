package com.msedcl.main.authentication.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.msedcl.main.authentication.service.UserService;

import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("userauthenticationapi")
public class UserController {

	public final UserService userService;

	/*
	 * @PostMapping("validate") public ResponseEntity<String>
	 * ValidateUserDetails(@RequestParam String username, @RequestParam String
	 * password) { if (userService.validate(username, password)) return
	 * ResponseEntity.status(HttpStatus.OK).body("User Validated Successfully");
	 * else return ResponseEntity.status(HttpStatus.NOT_FOUND).
	 * body("Invalid Username or Password");
	 * 
	 * }
	 */

	@PostMapping("validate")
	public ResponseEntity<String> ValidateUserDetails(@RequestParam String username, @RequestParam String password) {
		return ResponseEntity.status(HttpStatus.OK).body(userService.validate(username, password));

	}

}
