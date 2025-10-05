package com.bugtracker.controller;

import com.bugtracker.dto.BugRequestDTO;
import com.bugtracker.dto.BugResponseDTO;
import com.bugtracker.service.BugService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BugController.class)
@AutoConfigureMockMvc(addFilters = false) // ✅ Disable security filters (including JwtFilter)
public class BugControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BugService bugService;

    @MockBean
    private com.bugtracker.security.JwtFilter jwtFilter; // ✅ Prevent Spring from loading actual JwtFilter (and JwtUtil)

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser(username = "lead@mail.com", roles = {"LEAD"})
    public void testCreateBug() throws Exception {
        BugRequestDTO requestDTO = new BugRequestDTO();
        requestDTO.setTitle("Sample Bug");
        requestDTO.setDescription("Test Description");
        requestDTO.setAssignedToId(1L);
        requestDTO.setStatus("OPEN");

        BugResponseDTO mockBugResponse = new BugResponseDTO(
                1L, "Sample Bug", "Test Description", "OPEN", "developer@mail.com", null, null
        );

        when(bugService.createBug(any(BugRequestDTO.class))).thenReturn(mockBugResponse);

        mockMvc.perform(post("/api/bugs")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Sample Bug"));
    }

    @Test
    @WithMockUser(username = "developer@mail.com", roles = {"DEVELOPER"})
    public void testGetAssignedBugs() throws Exception {
        BugResponseDTO bug = new BugResponseDTO(
                1L, "Assigned Bug", "Bug description", "OPEN", "developer@mail.com", null, null
        );

        when(bugService.getBugsAssignedToCurrentUser()).thenReturn(List.of(bug));

        mockMvc.perform(get("/api/bugs/my-bugs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].title").value("Assigned Bug"));
    }
}
