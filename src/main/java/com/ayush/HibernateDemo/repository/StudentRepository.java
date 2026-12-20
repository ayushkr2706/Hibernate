package com.ayush.HibernateDemo.repository;

import com.ayush.HibernateDemo.enums.StudentStatus;
import com.ayush.HibernateDemo.model.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

@Repository
public class StudentRepository {

    @PersistenceContext
    private EntityManager entityManager;

    //create
    public void save(Student student){

        student.setStatus(StudentStatus.ACTIVE);
        entityManager.persist(student);
    }

    //read
    public Student findById(Long id){
        return entityManager.find(Student.class, id);
    }

    //delete
    public void remove(Student student){
        student.setStatus(StudentStatus.DELETED);
        entityManager.remove(student);
    }
}
