package com.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class Classes{
	
	@Autowired
	@Qualifier("telugu")
	private  Subjects subjects;
	
	public void Subclas() {
		System.out.println("Classe have Subjects");
		subjects.Subclas();
	}
}