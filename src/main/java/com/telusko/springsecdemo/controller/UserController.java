package com.telusko.springsecdemo.controller;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties.Authentication;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.util.JSONPObject;
import com.telusko.springsecdemo.model.User;
import com.telusko.springsecdemo.service.JwtService;
import com.telusko.springsecdemo.service.UserService;

@RestController
public class UserController {

	@Autowired
	private UserService service;
	
	@Autowired
	private JwtService jwtservice;
	
	@Autowired
	private AuthenticationManager authenticationmanager;
	
	@PostMapping("register")
	public User register(@RequestBody User user) {
	  return service.saveUser(user);
	}
	
	@PostMapping("login")
	public HashMap<String, Object> login(@RequestBody User user)
	{
		HashMap<String, Object> response =new HashMap<String, Object>();
		
		
		org.springframework.security.core.Authentication authentication = authenticationmanager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
		if(authentication.isAuthenticated())
		{
		    response.put("code", "SUCCESS");
		    response.put("message", "successfully generate the token");
			response.put("token", jwtservice.generateToken(user.getUsername()));
			
		}
			
		
		else
		{
			response.put("code", "ERROR");
		    response.put("message", "Authentication Error is occurred");
			response.put("token", null);
		}
		
		
		return response;
		
	}
	
}
