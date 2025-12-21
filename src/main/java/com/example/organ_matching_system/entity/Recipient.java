package com.example.organ_matching_system.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "recipient")
public class Recipient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer recipientId;

    private String name;
    private Integer age;
    @Column(name = "blood_group")
    private String bloodGroup;
    private String organNeeded;
    private Integer urgencyLevel;
    private Integer priorityScore;
    private String hospital;
    private String location;

    private Timestamp waitingSince;

    @PrePersist
    protected void onCreate() {
        waitingSince = new Timestamp(System.currentTimeMillis());
    }

    // Getters and Setters
    public Integer getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(Integer recipientId) {
        this.recipientId = recipientId;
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

    public String getBloodGroup() {
        return bloodGroup;
    }
    
    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getOrganNeeded() {
        return organNeeded;
    }
    
    public void setOrganNeeded(String organNeeded) {
        this.organNeeded = organNeeded;
    }

    public Integer getUrgencyLevel() {
        return urgencyLevel;
    }
    
    public void setUrgencyLevel(Integer urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }

    public Integer getPriorityScore() {
        return priorityScore;
    }
    
    public void setPriorityScore(Integer priorityScore) {
        this.priorityScore = priorityScore;
    }

    public String getHospital() {
        return hospital;
    }
    
    public void setHospital(String hospital) {
        this.hospital = hospital;
    }

    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }

    public Timestamp getWaitingSince() {
        return waitingSince;
    }
}
