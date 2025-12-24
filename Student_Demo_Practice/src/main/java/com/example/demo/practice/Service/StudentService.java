package com.example.demo.practice.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.practice.Entity.Student;
import com.example.demo.practice.Repository.StudentRepository;

import java.io.IOException;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    // Create or Update Student with ONE image
    public Student saveStudent(String name, String email, MultipartFile file,Student student) throws IOException {
     
        student.setName(name);
        student.setEmail(email);

        if (file != null && !file.isEmpty()) {
            student.setFileName(file.getOriginalFilename());
            student.setFileType(file.getContentType());
            student.setImage(file.getBytes());
        }

        return repo.save(student);
    }

    public List<String> getAllStudents() {
        return repo.findAll();
    }

    public String getStudentById(int id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteStudent(int id) {
        repo.deleteById(id);
    }
}
