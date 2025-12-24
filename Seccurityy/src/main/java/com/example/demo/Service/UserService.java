package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.model.User;
import com.example.demo.model.UserRepository;

public class UserService {

	@Autowired
	UserRepository userRepo;
	
	public  boolean Authanticate(String username,String password ) {
		User user = userRepo.findByDobAndPassword(username, password);
		return user!=null;
	}
	public void register(User user) {
		userRepo.save(user);
	}
}
