package com.ayush.HibernateDemo.model;

import com.ayush.HibernateDemo.enums.StudentStatus;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;

import java.util.Set;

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

    @Enumerated(EnumType.STRING)
    private StudentStatus status;

    @Transient      //Don't make a column in the database for this field.
    private String displayName;

    private int age;

    @JsonProperty("isMonitor")      //name of JSON property that maps to the isMonitor field
    @Convert(converter = BooleanToStringConverter.class)
    private Boolean isMonitor;

    @Embedded   //Include the fields of Address class inside the db table of this entity.
    private Address address;

    @ElementCollection
    @CollectionTable(
            name = "student_skills",
            joinColumns = @JoinColumn(name = "student_id")
    )
    private Set<String> skills;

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

    public StudentStatus getStatus() {
        return status;
    }

    public void setStatus(StudentStatus status) {
        this.status = status;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Boolean getMonitor() {
        return isMonitor;
    }

    public void setMonitor(Boolean monitor) {
        isMonitor = monitor;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public Set<String> getSkills() {
        return skills;
    }

    public void setSkills(Set<String> skills) {
        this.skills = skills;
    }
}
