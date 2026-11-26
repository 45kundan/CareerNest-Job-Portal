package com.example.job_portal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users", uniqueConstraints =
    @UniqueConstraint(columnNames = "email"))
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 120)
    private String name;
    @Column(nullable = false, unique = true, length = 180)
    private String email;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false, length = 30)
    private String role;
    @Column(length = 30)
    private String phone;
    @Column(length = 160)
    private String location;
    @Column(length = 2000)
    private String skills;
    @Column(length = 2000)
    private String education;
    @Column(length = 2000)
    private String experience;
    @Column(length = 255)
    private String resumeStoredName;
    @Column(length = 255)
    private String resumeOriginalName;
    @Column(length = 100)
    private String resumeContentType;
    @Column(length = 160)
    private String companyName;
    @Column(length = 255)
    private String companyWebsite;
    @Column(length = 160)
    private String companyLocation;
    @Column(length = 3000)
    private String companyDescription;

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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String v) {
        phone = v;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String v) {
        location = v;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String v) {
        skills = v;
    }

    public String getEducation() {
        return education;
    }

    public void setEducation(String v) {
        education = v;
    }

    public String getExperience() {
        return experience;
    }

    public void setExperience(String v) {
        experience = v;
    }

    public String getResumeStoredName() {
        return resumeStoredName;
    }

    public void setResumeStoredName(String v) {
        resumeStoredName = v;
    }

    public String getResumeOriginalName() {
        return resumeOriginalName;
    }

    public void setResumeOriginalName(String v) {
        resumeOriginalName = v;
    }

    public String getResumeContentType() {
        return resumeContentType;
    }

    public void setResumeContentType(String v) {
        resumeContentType = v;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String v) {
        companyName = v;
    }

    public String getCompanyWebsite() {
        return companyWebsite;
    }

    public void setCompanyWebsite(String v) {
        companyWebsite = v;
    }

    public String getCompanyLocation() {
        return companyLocation;
    }

    public void setCompanyLocation(String v) {
        companyLocation = v;
    }

    public String getCompanyDescription() {
        return companyDescription;
    }

    public void setCompanyDescription(String v) {
        companyDescription = v;
    }
}
