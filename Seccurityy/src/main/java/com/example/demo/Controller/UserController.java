package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.ui.Model;

import com.example.demo.Service.UserService;
import com.example.demo.model.User;

public class UserController {

	@Autowired
	UserService userService;
	@Bean
	public TaskExecutor taskExecutor() {
	    ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
	    executor.setThreadNamePrefix("Security-"); // Corrected thread name prefix
	    executor.initialize();
	    return executor;
	}
	
	public String registerpage(User user,Model model) {
		try {
			userService.register(user);
		model.addAttribute("message","Successfully Registered....");
		return "login";
		}catch(Exception e) {
			model.addAttribute("error","Registration Failed , User Already Exists");
			return "register";
		}
	}
}
