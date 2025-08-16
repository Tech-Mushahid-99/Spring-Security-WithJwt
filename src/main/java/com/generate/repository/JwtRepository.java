package com.generate.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.generate.model.JwtEntity;


@Repository
public interface JwtRepository extends JpaRepository<JwtEntity, Integer> {
	public JwtEntity  findByUserName(String username);

}
