package com.example.demo.service;

//import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import com.example.demo.model.User;





public  interface UserRepository extends CrudRepository<User,Integer>{

	void save(int userid);

	void findById(User user);

	void deleteById(User user);

	

}