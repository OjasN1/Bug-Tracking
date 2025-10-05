package com.bugtracker.dto;

public class BugRequestDTO {
    private String title;
    private String description;
    private String status;       // "OPEN", "IN_PROGRESS", etc.
    private Long assignedToId;   // userId of the developer

    // Getters and Setters

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }

    public void setDescription(String description) { this.description = description; }

    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public Long getAssignedToId() { return assignedToId; }

    public void setAssignedToId(Long assignedToId) { this.assignedToId = assignedToId; }
}
