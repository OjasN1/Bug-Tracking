package com.bugtracker.dto;

import java.time.LocalDateTime;
public class BugResponseDTO {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String assignedToEmail;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public BugResponseDTO(Long id, String title, String description, String status, String assignedToEmail,LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.assignedToEmail = assignedToEmail;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters
    public Long getId() { return id; }

    public String getTitle() { return title; }

    public String getDescription() { return description; }

    public String getStatus() { return status; }

    public String getAssignedToEmail() { return assignedToEmail; }

    public LocalDateTime getCreatedAt() { return createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
