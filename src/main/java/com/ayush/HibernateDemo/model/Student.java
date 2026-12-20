package com.ayush.HibernateDemo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_name",
            nullable = false,
            length = 100)
    private String name;

    @Column(unique = true,          //Can't be duplicate
            nullable = false,       //Can't have null values in the database
            length = 150,
            insertable = true,      //Can participate in INSERT statements
            updatable = true)       //Can participate in UPDATE statements
    private String email;

    private int age;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }
}
