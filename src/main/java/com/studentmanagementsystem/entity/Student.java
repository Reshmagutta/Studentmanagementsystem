package com.studentmanagementsystem.entity;

import jakarta.persistence.*;

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String course;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false, unique = true)
    private Long mobileNo;

    @Column(nullable = false)
    private String enrollDate;

    @Column(nullable = false)
    private String password;

    // No-args constructor (REQUIRED)
    public Student() {}

    // Parameterized constructor (FIXED)
    public Student(Integer id, String name, String course, String email,
                   Long mobileNo, String enrollDate, String password) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.email = email;
        this.mobileNo = mobileNo;
        this.enrollDate = enrollDate;
        this.password = password;
    }

    // ✅ GETTERS & SETTERS (WRAPPER TYPES)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Long getMobileNo() {
        return mobileNo;
    }

    public void setMobileNo(Long mobileNo) {
        this.mobileNo = mobileNo;
    }

    // other getters/setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEnrollDate() {
        return enrollDate;
    }

    public void setEnrollDate(String enrollDate) {
        this.enrollDate = enrollDate;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
