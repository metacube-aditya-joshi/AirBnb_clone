package com.aditya.airbnb.service.implementations;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.aditya.airbnb.entity.User;
import com.aditya.airbnb.exception.ResourceNotFoundException;
import com.aditya.airbnb.repository.UserRepository;
import com.aditya.airbnb.service.interfaces.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImplenentation implements UserService ,UserDetailsService{
    private final UserRepository userRepository; 
    @Override
    public User getUserById(Long id) {
       return userRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User not found with user id :"+id) );
    }
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElse(null);
    }

}
