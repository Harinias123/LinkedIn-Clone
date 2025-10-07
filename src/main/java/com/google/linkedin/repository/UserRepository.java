package com.google.linkedin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.google.linkedin.entity.User;


public interface UserRepository extends JpaRepository<User, Integer>{

	List<User> findUserByName(String name);

	

}
