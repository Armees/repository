package com.armees.Armees.HW.Member;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "members")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "name")
    private String name;
    @Column(name = "studyClass")
    private String studyClass;
    @Column(name = "email")
    private String email;
    public Member() {
    }
    public Member(String name, String studyClass, String email) {
        this.name = name;
        this.studyClass = studyClass;
        this.email = email;
    }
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
    public String getStudyClass() {
        return studyClass;
    }
    public void setStudyClass(String studyClass) {
        this.studyClass = studyClass;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    @Override
    public String toString() {
        return "Member [id=" + id + ", name=" + name + ", desc=" +
                studyClass + ", email=" + email + "]";
    }
}