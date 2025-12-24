package com.demoannoitations.test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;

@Component
public class Companies {
	@Autowired
    @Qualifier("tesla")

	private Cars cars;

	public void Carcompanies() {
		System.out.println("Manufacturing Cars Are different Models");
		cars.Carcompanies();
	}
}