package com.isr.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "functional_requirement")
public class FunctionalRequirement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "functional_requirement", columnDefinition = "TEXT")
    private String functionalRequirement;

    @Column(name = "lean_ix")
    private String leanIX;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public FunctionalRequirement() {
        this.createdAt = LocalDateTime.now();
    }

    public FunctionalRequirement(String functionalRequirement, String leanIX) {
        this();
        this.functionalRequirement = functionalRequirement;
        this.leanIX = leanIX;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFunctionalRequirement() {
        return functionalRequirement;
    }

    public void setFunctionalRequirement(String functionalRequirement) {
        this.functionalRequirement = functionalRequirement;
    }

    public String getLeanIX() {
        return leanIX;
    }

    public void setLeanIX(String leanIX) {
        this.leanIX = leanIX;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "FunctionalRequirement{" +
                "id=" + id +
                ", functionalRequirement='" + functionalRequirement + '\'' +
                ", leanIX='" + leanIX + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
} 