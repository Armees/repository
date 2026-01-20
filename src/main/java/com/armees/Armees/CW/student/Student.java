package com.armees.Armees.CW.student;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "students")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "fullName")
    private String fullName;
    @Column(name = "grade")
    private int grade;
    @Column(name = "email")
    private String email;
    @Column(name = "active")
    private boolean active;

    public Student() {
    }

    public Student(String fullName,int grade,String email,boolean active) {
        this.fullName = fullName;
        this.grade = grade;
        this.email = email;
        this.active = active;
    }

    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public int getGrade() {
        return grade;
    }
    public void setGrade(int grade) {
        this.grade = grade;
    }
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", fullName=" + fullName + ", grade=" + grade + ", email=" + email +", active=" + active + "]";
    }
}


