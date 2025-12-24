package com.demoannoitations.Demotest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Required;

public class Customer {
	
	
	  private String Car = "Volvo";
	  @Required
	  public void setCar(String Car) {
		  this.Car=Car;
	  }
	  public String getCar() {
		  return Car;
	  }
	  
}