package com.example.demo.model;


import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user")
@Component
public class User {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
	private String dob;
	private String gender;
	private String qlfy;
	private String hb;

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id=id;
	}
	@Column(name ="Name")
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Column(name ="Dob")
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	@Column(name ="Gender")
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Column(name ="Qualification")
	public String getQlfy() {
		return qlfy;
	}
	public void setQlfy(String qlfy) {
		this.qlfy = qlfy;
	}
	@Column(name ="Hobbies")
	public String getHb() {
		return hb;
	}
	public void setHb(String hb) {
		this.hb = hb;
	}
	@Override
	public String toString() {
		return "User [name=" + name + ", dob=" + dob + ", gender=" + gender + ", qlfy=" + qlfy + ", hb=" + hb + "]";
	}

}
