package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class DemoSub{
	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DemoSub.class, args);
		
		Classes classes = context.getBean(Classes.class);
		classes.Subclas();
		
	}
}
