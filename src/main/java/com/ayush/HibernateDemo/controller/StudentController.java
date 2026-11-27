package com.ayush.HibernateDemo.controller;

import com.ayush.HibernateDemo.model.Student;
import com.ayush.HibernateDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<String> createStudent(@RequestBody Student student){
        studentService.createStudent(student);
        return ResponseEntity.status(HttpStatus.CREATED).body("Student Created");
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id){
        Student fetchedStudent = studentService.getStudentById(id);
        return ResponseEntity.status(HttpStatus.OK).body(fetchedStudent);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateStudent(@RequestBody Student student,
                                                @PathVariable Long id){
        studentService.updateStudent(student, id);
        return ResponseEntity.status(HttpStatus.OK).body("Student Updated");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return ResponseEntity.status(HttpStatus.OK).body("Student deleted");
    }
}
