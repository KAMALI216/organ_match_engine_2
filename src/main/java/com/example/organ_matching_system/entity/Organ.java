package com.example.organ_matching_system.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "organ")
public class Organ {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer organId;

    @ManyToOne
    @JoinColumn(name = "donor_id")
    private Donor donor;

    private String organType;
    private String bloodGroup;
    private String status;
    private Timestamp harvestedTime;
    private Timestamp expiryTime;

    @PrePersist
    protected void onCreate() {
        harvestedTime = new Timestamp(System.currentTimeMillis());
        if (status == null) status = "AVAILABLE";
    }

    // Getters and Setters
    public Integer getOrganId() {
        return organId;
    }

    public void setOrganId(Integer organId) {
        this.organId = organId;
    }

    public Donor getDonor() {
        return donor;
    }

    public void setDonor(Donor donor) {
        this.donor = donor;
    }

    public String getOrganType() {
        return organType;
    }

    public void setOrganType(String organType) {
        this.organType = organType;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getHarvestedTime() {
        return harvestedTime;
    }

    public Timestamp getExpiryTime() {
        return expiryTime;
    }

    public void setExpiryTime(Timestamp expiryTime) {
        this.expiryTime = expiryTime;
    }
}
