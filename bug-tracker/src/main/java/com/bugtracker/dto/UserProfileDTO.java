package com.bugtracker.dto;

public class UserProfileDTO {
    private Long id;
    private String name;
    private String email;
    private String role;

    // Constructor
    public UserProfileDTO(Long id,String name, String email,  String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }


    public String getRole() {
        return role;
    }
}
