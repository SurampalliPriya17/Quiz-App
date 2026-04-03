package com.Priya.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Priya.demo.Entity.User;
import com.Priya.demo.Repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository userRepository;

	public String register(User user) {
		userRepository.save(user);
		return "User Registered Successfully";
	}
	
}
