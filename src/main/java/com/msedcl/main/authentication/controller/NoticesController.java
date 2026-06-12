package com.msedcl.main.authentication.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mynotices")
public class NoticesController {
	

	@GetMapping
	public ResponseEntity<String> testMyNotices(){
		return ResponseEntity.status(HttpStatus.OK).body("Notices is Working");
	}

}
