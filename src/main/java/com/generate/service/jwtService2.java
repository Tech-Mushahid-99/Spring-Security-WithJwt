package com.generate.service;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.generate.model.JwtEntity;

public class jwtService2 implements UserDetails {

   JwtEntity jwtEntity;
   

	

	public jwtService2(JwtEntity jwtEntity) {
	super();
	this.jwtEntity = jwtEntity;
}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		// TODO Auto-generated method stub
		return List.of(new SimpleGrantedAuthority(jwtEntity.getRole()));
	}

	@Override
	public String getPassword() {
		// TODO Auto-generated method stub
		return jwtEntity.getPassword();
	}

	@Override
	public String getUsername() {
		// TODO Auto-generated method stub
		return jwtEntity.getUserName();
	}

}
