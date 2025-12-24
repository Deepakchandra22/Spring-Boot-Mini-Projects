package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.User;
import com.example.demo.service.UserService;

@Controller
public class UserController {

	@Autowired
	private UserService userService;
	@Autowired
	User user;
	
	@GetMapping("/")
	public String index() {
		return "index";
	}

	@GetMapping("/welcome")
	public String welcome(Model model,User user) {
       model.addAttribute("message","Welcome to the User Management System..!");
       model.addAttribute("Name",user.getName());
       model.addAttribute("Dob", user.getDob());
       model.addAttribute("Gender", user.getGender());
	   model.addAttribute("qlfy", user.getQlfy());
	   model.addAttribute("hb", user.getHb());
	   User user_inserted = userService.save(user);
	   model.addAttribute("message", user_inserted.getId() + " Inserted Successfully ");

	   return "welcome";
	  
		
	}

	@GetMapping("/user")
	public String getUserList(Model model) {
		model.addAttribute("users", userService.getAllUser());
		return "userList";
	}

	@GetMapping("/user/edit/{id}")
	public String editUser(@PathVariable("id") int id, Model model) {
		User user = userService.getUserByid(id);
		model.addAttribute("user", user);
		
	
//    //	System.out.println(user.toString());
//
//		// validate
//	System.out.println(user.getName());
//	System.out.println(user.getDob());
//	System.out.println(user.getGender());
//	System.out.println(user.getqlfy());
//	System.out.println(user.gethb());
	return "editUser";
	}
//     public String welcome(Model model) {
//		model.addAttribute= model.addAttribute("Name", user.getName());
//		model.addAttribute("Dob", user.getDob());
//		model.addAttribute("Gender", user.getGender());
//		model.addAttribute("qlfy", user.getqlfy());
//		model.addAttribute("hb", user.gethb());
//     }
//		@SuppressWarnings("unused")
//		User user_inserted = userService.save(user);
//		model.addAttribute("message", user_inserted.getid() + " Inserted Successfully ");
//		return "welcome";
//	}

	@PostMapping("/user/edit/{id}")
	public String updateUser(@ModelAttribute User user) {
		userService.save(user);
		return "redirect:/user";
	}

	@GetMapping("/delete/{id}")
	public String deleteById(@PathVariable("id") int userid) {
		User user =userService.findById(userid);
		userService.deleteById(user);
		return "userList";
	}
}
//	@PostMapping("/user{userid}")
//	public String updateByuserId(@PathVariable(value="userid")int userid) {
//		userService.saveOrUpdate(userid);
//		return userid;
