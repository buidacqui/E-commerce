package com.pvq.service;

import com.pvq.model.User;
import com.pvq.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserServiceImplementation implements UserDetailsService {

    private UserRepository userRepository;

    public CustomUserServiceImplementation(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Tìm user trong database theo email (hoặc username)
    	User user = userRepository.findByEmail(username);
    	if (user == null) {
    	    throw new UsernameNotFoundException("User not found with email: " + username);
    	}

    	// Lấy roles từ User (ví dụ user có getRole() trả về "ROLE_USER" hoặc "ROLE_ADMIN")
    	List<GrantedAuthority> authorities = new ArrayList<>();

    	// Trả về UserDetails cho Spring Security
    	return new org.springframework.security.core.userdetails.User(
    	        user.getEmail(),
    	        user.getPassword(),
    	        authorities
    	);
    }
}
