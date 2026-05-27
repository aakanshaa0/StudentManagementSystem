package com.myapp.studentapp.entity;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String course;
    private int marks;
    private String username;
    public Student() {
    }
    public Student(String name, String course, int marks, String username) {
        this.name = name;
        this.course = course;
        this.marks = marks;
        this.username = username;
    }
}