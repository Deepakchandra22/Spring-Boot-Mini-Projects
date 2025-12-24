package com.example.demo.practice.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.practice.Entity.Student;

public interface StudentRepository extends JpaRepository<String,Integer>{

	Student save(Student student);

}
