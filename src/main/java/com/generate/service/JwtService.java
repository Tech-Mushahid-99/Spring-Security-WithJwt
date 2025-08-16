package com.generate.service;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.generate.model.JwtEntity;
import com.generate.repository.JwtRepository;

@Service
public class JwtService implements UserDetailsService {

	@Autowired
	private JwtRepository repository;
	
	@Autowired
	private PasswordEncoder encoder;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		System.out.println(username+"++=========================================");
		JwtEntity findbyusername = repository.findByUserName(username);
		System.out.println("-------"+findbyusername);
		if (findbyusername==null) {
			throw new RuntimeException("nahi chala");
		}
		return new jwtService2(findbyusername);
		
		
	}
     public JwtEntity saveuser(JwtEntity entity) {
    	 entity.setPassword(encoder.encode(entity.getPassword()));
		return repository.save(entity);
    	 
     }
    
}
