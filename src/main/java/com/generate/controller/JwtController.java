package com.generate.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.generate.helper.JwtHelper;
import com.generate.model.JwtEntity;
import com.generate.model.JwtRequest;
import com.generate.model.JwtResponse;
import com.generate.service.JwtService;

@RestController
@RequestMapping
public class JwtController {

	@Autowired
	private UserDetailsService service;
	@Autowired
	private JwtHelper helper;

	@Autowired
	private JwtService servicez;
	@Autowired
	private AuthenticationManager manager;

	@PostMapping("/signin")
	public JwtResponse jResponse(@RequestBody JwtRequest request) {
		System.out.println("+++++++++++"+request);
		manager.authenticate(new UsernamePasswordAuthenticationToken(request.getUserName(), request.getPassword()));

		UserDetails userDetails = service.loadUserByUsername(request.getUserName());
		String token = helper.geneRateToken(userDetails.getUsername());
		return new JwtResponse(token, userDetails.getUsername());

	}

	@GetMapping("/mush")
	public String vazlid() {
		return "Token Valid";
	}

    @PostMapping("/save")
    public JwtEntity saveuser(@RequestBody JwtEntity entity) {
    	System.out.println(entity);
		return servicez.saveuser(entity) ;
    }
}
