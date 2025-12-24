package com.example.demo.practice.Entity;

import java.util.Arrays;

import jakarta.persistence.*;

@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    @Column(name="name")
    private String name;
    @Column(name= "Email")
    private String email;
    @Column(name="Dob")
    private String Dob;
    @Column(name="Percentage")
    private Float Percentage;
    @Lob
    private byte[] image;   // Only one image per student

    public Student(String name, String email, String dob, Float percentage, String fileName, String fileType,
			byte[] image) {
		super();
		this.name = name;
		this.email = email;
		Dob = dob;
		Percentage = percentage;
		this.fileName = fileName;
		this.fileType = fileType;
		this.image = image;
	}

	public int getId() {
		return Id;
	}

	public void setId(int id) {
		Id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getDob() {
		return Dob;
	}

	public void setDob(String dob) {
		Dob = dob;
	}

	public Float getPercentage() {
		return Percentage;
	}

	public void setPercentage(Float percentage) {
		Percentage = percentage;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFileType() {
		return fileType;
	}

	public void setFileType(String fileType) {
		this.fileType = fileType;
	}

	public byte[] getImage() {
		return image;
	}

	public void setImage(byte[] image) {
		this.image = image;
	}

	// One image file
    private String fileName;
    private String fileType;

   

	@Override
	public String toString() {
		return "Student [Id=" + Id + ", name=" + name + ", email=" + email + ", Dob=" + Dob + ", Percentage="
				+ Percentage + ", fileName=" + fileName + ", fileType=" + fileType + ", image=" + Arrays.toString(image)
				+ "]";
	}
    
}
