package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.User;

@Service
public class UserService {

	@Autowired
	User user;
	 @Autowired
	    private UserRepository userRepo;

	    public List<User> getAllUser() {
	        return (List<User>) userRepo.findAll();
	    }

	public User getUserByid(int id) {
		return userRepo.findById(id).orElse(null);
	}

	public User save(User user) {
		return userRepo.save(user);
	}

	public User deleteById(User user) {
		 userRepo.deleteById(user);
		return user;
	}

	public User findById(int userid) {
		userRepo.findById(user);
		return user;
	}

	

}
