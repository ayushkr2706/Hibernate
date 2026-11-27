package com.ayush.HibernateDemo.service;

import com.ayush.HibernateDemo.model.Student;
import com.ayush.HibernateDemo.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    @Transactional
    public void createStudent(Student student){
        studentRepository.save(student);
    }

    @Transactional
    public Student getStudentById(Long id){
        return studentRepository.findById(id);
    }

    @Transactional
    public void updateStudent(Student student, Long id){
        Student s = studentRepository.findById(id);
        if(s == null){
            throw new RuntimeException("Student not found");
        }
        else {
            s.setName(student.getName());
            s.setEmail(student.getEmail());
            s.setAge(student.getAge());
        }
    }

    @Transactional
    public void deleteStudent(Long id){
        Student s = studentRepository.findById(id);
        if(s == null){
            throw new RuntimeException("Student not found");
        }
        else {
            studentRepository.remove(s);
        }
    }
}
