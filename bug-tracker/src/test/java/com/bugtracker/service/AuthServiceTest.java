package com.bugtracker.service;

import com.bugtracker.dto.AuthResponse;
import com.bugtracker.dto.LoginRequest;
import com.bugtracker.dto.RegisterRequest;
import com.bugtracker.model.User;
import com.bugtracker.repository.UserRepository;
import com.bugtracker.security.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class AuthServiceTest {

    private UserRepository userRepo;
    private PasswordEncoder passwordEncoder;
    private JwtUtil jwtUtil;
    private AuthService authService;

    @BeforeEach
    void setUp() {
        userRepo = mock(UserRepository.class);
        passwordEncoder = mock(PasswordEncoder.class);
        jwtUtil = mock(JwtUtil.class);
        authService = new AuthService(userRepo, passwordEncoder, jwtUtil); // ✅ uses test constructor
    }

    @Test
    void testRegister_Success() {
        RegisterRequest request = new RegisterRequest();
        request.setEmail("test@mail.com");
        request.setPassword("pass123");
        request.setName("Test User");
        request.setRole("DEVELOPER");

        when(passwordEncoder.encode("pass123")).thenReturn("encoded-pass");
        when(jwtUtil.generateToken("test@mail.com", "DEVELOPER")).thenReturn("mock-token");

        AuthResponse response = authService.register(request);

        assertNotNull(response);
        assertEquals("mock-token", response.getToken());

        verify(userRepo, times(1)).save(any(User.class));
    }

    @Test
    void testLogin_Success() {
        LoginRequest request = new LoginRequest();
        request.setEmail("test@mail.com");
        request.setPassword("pass123");

        User mockUser = new User();
        mockUser.setEmail("test@mail.com");
        mockUser.setPassword("encoded-pass");
        mockUser.setRole("DEVELOPER");

        when(userRepo.findByEmail("test@mail.com")).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches("pass123", "encoded-pass")).thenReturn(true);
        when(jwtUtil.generateToken("test@mail.com", "DEVELOPER")).thenReturn("mock-token");

        AuthResponse response = authService.login(request);

        assertNotNull(response);
        assertEquals("mock-token", response.getToken());
    }

    @Test
    void testLogin_InvalidPassword() {
        LoginRequest request = new LoginRequest();
        request.setEmail("test@mail.com");
        request.setPassword("wrong");

        User mockUser = new User();
        mockUser.setEmail("test@mail.com");
        mockUser.setPassword("encoded-pass");
        mockUser.setRole("DEVELOPER");

        when(userRepo.findByEmail("test@mail.com")).thenReturn(Optional.of(mockUser));
        when(passwordEncoder.matches("wrong", "encoded-pass")).thenReturn(false);

        RuntimeException ex = assertThrows(RuntimeException.class, () ->
                authService.login(request));

        assertEquals("Invalid credentials", ex.getMessage());
    }
}
