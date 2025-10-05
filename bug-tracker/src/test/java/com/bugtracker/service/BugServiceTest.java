package com.bugtracker.service;

import com.bugtracker.dto.BugRequestDTO;
import com.bugtracker.dto.BugResponseDTO;
import com.bugtracker.model.Bug;
import com.bugtracker.model.User;
import com.bugtracker.repository.BugRepository;
import com.bugtracker.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class BugServiceTest {

    private BugRepository bugRepo;
    private UserRepository userRepo;
    private BugService bugService;

    @BeforeEach
    public void setup() {
        bugRepo = mock(BugRepository.class);
        userRepo = mock(UserRepository.class);
        bugService = new BugService(bugRepo, userRepo);
    }

    @Test
    public void testCreateBug_Success() {
        // Arrange
        BugRequestDTO request = new BugRequestDTO();
        request.setTitle("Login not working");
        request.setDescription("User can't log in");
        request.setStatus("OPEN");
        request.setAssignedToId(1L);  // ✅ use assignedToId, not email

        User mockUser = new User();
        mockUser.setId(1L);
        mockUser.setEmail("developer@mail.com");

        when(userRepo.findById(1L)).thenReturn(Optional.of(mockUser));

        Bug savedBug = new Bug("Login not working", "User can't log in", "OPEN", mockUser);
        savedBug.setId(100L);  // fake DB id

        when(bugRepo.save(any(Bug.class))).thenReturn(savedBug);

        // Act
        BugResponseDTO response = bugService.createBug(request);

        // Assert
        assertNotNull(response);
        assertEquals("Login not working", response.getTitle());
        assertEquals("OPEN", response.getStatus());
        assertEquals("developer@mail.com", response.getAssignedToEmail());
    }
}
