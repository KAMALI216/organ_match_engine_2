package com.example.organ_matching_system.entity;


import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "notification")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer notificationId;

    private String recipientType;
    private Integer recipientId;
    private String message;
    private String sentVia;
    private Timestamp sentAt;

    @PrePersist
    protected void onCreate() {
        sentAt = new Timestamp(System.currentTimeMillis());
    }

    // Getters and Setters
    public Integer getNotificationId() {
        return notificationId;
    }

    public String getRecipientType() {
        return recipientType;
    }

    public void setRecipientType(String recipientType) {
        this.recipientType = recipientType;
    }

    public Integer getRecipientId() {
        return recipientId;
    }

    public void setRecipientId(Integer recipientId) {
        this.recipientId = recipientId;
    }

    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }

    public String getSentVia() {
        return sentVia;
    }
    
    public void setSentVia(String sentVia) {
        this.sentVia = sentVia;
    }

    public Timestamp getSentAt() {
        return sentAt;
    }
}
