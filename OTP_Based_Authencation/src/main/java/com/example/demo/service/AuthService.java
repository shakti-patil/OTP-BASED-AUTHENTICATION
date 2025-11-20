package com.example.demo.service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;


import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Token;
import com.example.demo.entity.User;
import com.example.demo.repository.TokenRepository;
import com.example.demo.repository.UserRepository;

@Service
public class AuthService {
	
	UserRepository userRepository;
	
	TokenRepository tokenRepository;
	
	JavaMailSender javaMailSender;
	
	public AuthService(UserRepository userRepository, TokenRepository tokenRepository, JavaMailSender javamailsender) {
		this.userRepository=userRepository;
		this.tokenRepository=tokenRepository;
		this.javaMailSender=javamailsender;
	}
	
	public String verifyUser(String username, String password) {
		
		User user = userRepository.findByUsername(username);
		if(user != null && password.equals(user.getPassword())) {
		//LOGIC OF SENDING MAIL TO USER WITH OPT
			Random random = new Random();
			int randomotp=random.nextInt(999999);
			String otp = String.format("%06d", randomotp);
			//Generate otp token
			
			//create token object to store in DB
			 
			//send mail with otp to user email
			Token token = new Token();
			token.setUser(user);
			token.setOtp(otp);
			token.setCreatedAt(LocalDateTime.now());
			tokenRepository.save(token);
			
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(user.getEmail());
			message.setSubject("Your OTP Code");
			message.setText("Your OTP is: " + otp);
			
			javaMailSender.send(message);
				return "Success";

	} else {
		return "Failure";
	}
}
	
	public String verify(String otp) {
		Token token = tokenRepository.findByOtp(otp);
		if(token!=null) {
			if (ChronoUnit.MINUTES.between(token.getCreatedAt(), LocalDateTime.now()) > 1) {
				tokenRepository.delete(token);
				return "expired";
			}
			return "success";
		}
		else {
			return "failure";
		}
	}
}
