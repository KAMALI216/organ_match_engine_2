package com.example.organ_matching_system.entity;


import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "donor")
public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer donorId;

    private String name;
    private Integer age;
    private String gender;
    private String bloodGroup;
    private String contact;
    private String location;
    private Boolean consent;
    private String medicalStatus;

    private Timestamp registeredDate;

    @PrePersist
    protected void onCreate() {
        registeredDate = new Timestamp(System.currentTimeMillis());
    }

    // Getters and Setters
    public Integer getDonorId() {
        return donorId;
    }

    public void setDonorId(Integer donorId) {
        this.donorId = donorId;
    }

    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }
    
    public void setAge(Integer age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }
    
    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }
    
    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getContact() {
        return contact;
    }
    
    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }

    public Boolean getConsent() {
        return consent;
    }
    
    public void setConsent(Boolean consent) {
        this.consent = consent;
    }

    public String getMedicalStatus() {
        return medicalStatus;
    }
    
    public void setMedicalStatus(String medicalStatus) {
        this.medicalStatus = medicalStatus;
    }

    public Timestamp getRegisteredDate() {
        return registeredDate;
    }
}

