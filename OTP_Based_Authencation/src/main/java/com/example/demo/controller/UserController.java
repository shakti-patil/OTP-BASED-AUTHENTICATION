package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.AuthService;

@Controller
@RequestMapping("/api")
public class UserController {

	AuthService authservice;
	
	public UserController(AuthService authservice) {
		this.authservice=authservice;
	}
	
	@GetMapping("/")
	public String home() {
		return "login";
	}
	
	@PostMapping("/auth/login")
	public String login(@RequestParam("un") String username, @RequestParam("up") String password) {
		
		String result= authservice.verifyUser(username, password);
		if(result.equalsIgnoreCase("Success")) {
			return "verify";
		}
		else {
			return "login";
		}
		
	}
	@PostMapping("/auth/verify")
	public String verifyOtp(@RequestParam("otp") String otp) {
		String result=authservice.verify(otp);
		if(result.equalsIgnoreCase("failure")) {
			return "verify";
		}
		else if(result.equalsIgnoreCase("expired")) {
			return "login";
		}
		else {
			return "success";
		}
	}
}
