package com.aditya.airbnb.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aditya.airbnb.entity.User;

public interface UserRepository  extends JpaRepository<User,Long>{

    Optional<User> findByEmail(String email);

    
}
