package com.example.demo.practice.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.practice.Entity.Student;
import com.example.demo.practice.Repository.StudentRepository;

@RestController
@RequestMapping("/students") // Swagger base URL
public class StudentController {

    @Autowired
    private StudentRepository studentRepo;

    // 🔹 Get all students
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    // 🔹 Get student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Integer id) {
        return studentRepo.findById(id).orElse(null);
    }

    // 🔹 Create Student with image upload
    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(
            @RequestParam("sname") String name,
            @RequestParam("age") int age,
            @RequestParam("percentage") double percentage,
            @RequestParam(value = "image", required = false) MultipartFile file) throws IOException {

        Student student = new Student();
        student.setName(name);
        student.setAge(age);
        student.setPercentage(percentage);

        if (file != null && !file.isEmpty()) {
            student.setImageData(file.getBytes());
        }

        return studentRepo.save(student);
    }

    // 🔹 Update Student
    @PutMapping("/update/{id}")
    public Student updateStudent(
            @PathVariable Integer id,
            @RequestParam("sname") String name,
            @RequestParam("age") int age,
            @RequestParam("percentage") double percentage,
            @RequestParam(value = "image", required = false) MultipartFile file) throws IOException {

        Student student = studentRepo.findById(id).orElse(null);
        if (student != null) {
            student.setName(name);
            student.setAge(age);
            student.setPercentage(percentage);

            if (file != null && !file.isEmpty()) {
                student.setImageData(file.getBytes());
            }

            return studentRepo.save(student);
        }
        return null;
    }

    // 🔹 Delete Student
    @DeleteMapping("/delete/{id}")
    public String deleteStudentById(@PathVariable Integer id) {
        studentRepo.deleteById(id);
        return "Student deleted successfully";
    }

    // 🔹 Download Student Image
    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> downloadImage(@PathVariable Integer id) {
        Student student = studentRepo.findById(id).orElse(null);

        if (student == null || student.getImageData() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=student_" + id + "_image.jpg")
                .contentType(MediaType.IMAGE_JPEG) // assumes JPG, can be dynamic if stored
                .body(student.getImageData());
    }
}
package com.example.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.practice.Entity.Student;
import com.example.demo.practice.Service.StudentService;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService service;

    // CREATE
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam(required = false) MultipartFile file) throws IOException {
        return ResponseEntity.ok(service.saveStudent(name, email, file, null));
    }

    // READ All
    @GetMapping
    public List<String> getAllStudents() {
        return service.getAllStudents();
    }

    // READ One
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id) {
        return service.getStudentById(id);
    }

    // DOWNLOAD Image
    @GetMapping("/{id}/image")
    public ResponseEntity<byte[]> downloadImage(@PathVariable int id) {
        Student student = service.getStudentById(id);
        if (student == null || student.getImage() == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + student.getFileName() + "\"")
                .contentType(MediaType.parseMediaType(student.getFileType()))
                .body(student.getImage());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return "Student deleted with id " + id;
    }
}
