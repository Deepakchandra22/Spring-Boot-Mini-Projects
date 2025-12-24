package com.example.demo.practice.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "Name")
    private String name;

    @Column(name = "Age")
    private int age;

    @Column(name = "Percentage")
    private double percentage;

    @Lob
    @Column(name = "Image_Data")
    private byte[] imageData;  // one image per student (BLOB)

    public Student() {}

    public Student(String name, int age, double percentage, byte[] imageData) {
        this.name = name;
        this.age = age;
        this.percentage = percentage;
        this.imageData = imageData;
    }

    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getPercentage() { return percentage; }
    public void setPercentage(double percentage) { this.percentage = percentage; }

    public byte[] getImageData() { return imageData; }
    public void setImageData(byte[] imageData) { this.imageData = imageData; }

    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", age=" + age +
                ", percentage=" + percentage +
                ", imageData=" + (imageData != null ? imageData.length + " bytes" : null) + "]";
    }
}
