package com.msedcl.main.authentication.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("mycontactus")
public class ContactusController {
	@GetMapping
	public ResponseEntity<String> testMyContactUs(){
		return ResponseEntity.status(HttpStatus.OK).body("Contact US is Working");
	}

}
