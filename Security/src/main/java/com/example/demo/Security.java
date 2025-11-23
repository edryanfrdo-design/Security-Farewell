package com.example.demo;

import org.springframework.web.bind.annotation.*;
@RestController

public class Security {
	@GetMapping("/run")
	public String hello() {
	return "Security created";
	
	}
}

