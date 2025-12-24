package com.demoannoitations.Demotest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class Person{
//	private Customer customer;
	@Autowired
//	public Person(Customer customer) {
//		this.customer=customer;
//	}
	
	 Customer customer = new Customer();{
		System.out.println("customer");
	 }
    }

