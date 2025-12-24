package com.demoannoitations.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoCars {

	public static void main(String []args) {
		
		ApplicationContext context = SpringApplication.run(DemoCars.class, args);
		
		Companies companies = context.getBean(Companies.class);
		companies.Carcompanies();
	}
}
