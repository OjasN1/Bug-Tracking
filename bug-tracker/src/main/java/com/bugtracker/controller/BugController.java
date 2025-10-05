package com.bugtracker.controller;

import com.bugtracker.dto.BugSummaryDTO;
import com.bugtracker.dto.BugStatusUpdateDTO;
import com.bugtracker.dto.BugRequestDTO;
import com.bugtracker.dto.BugResponseDTO;
import com.bugtracker.service.BugService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bugs")
public class BugController {

    @Autowired
    private BugService bugService;

    // 🔹 Create a new bug (ADMIN only)
    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public BugResponseDTO createBug(@RequestBody BugRequestDTO request) {
        return bugService.createBug(request);
    }

    // 🔹 Delete a bug (ADMIN only)
    @PreAuthorize("hasAuthority('ADMIN')")
    @DeleteMapping("/{id}")
    public void deleteBug(@PathVariable Long id) {
        bugService.deleteBug(id);
    }

    // 🔹 Update bug status (USER or ADMIN)
    @PreAuthorize("hasAuthority('ADMIN') or hasAuthority('USER')")
    @PutMapping("/{id}/status")
    public BugResponseDTO updateStatus(@PathVariable Long id, @RequestBody BugStatusUpdateDTO dto) {
        return bugService.updateBugStatus(id, dto.getStatus());
    }

    // 🔹 Get all bugs (ADMIN only)
    @PreAuthorize("hasAuthority('ADMIN')")
    @GetMapping
    public List<BugResponseDTO> getAllBugs() {
        return bugService.getAllBugs();
    }

    // 🔹 Get bugs assigned to the current user (USER or ADMIN)
    @PreAuthorize("hasAuthority('USER') or hasAuthority('ADMIN')")
    @GetMapping("/my-bugs")
    public List<BugResponseDTO> getAssignedBugs() {
        return bugService.getBugsAssignedToCurrentUser();
    }
    @GetMapping("/summary")
    @PreAuthorize("hasAuthority('ADMIN') or hasAuthority('USER')")
    public BugSummaryDTO getBugSummary() {
        return bugService.getBugSummary();
    }

}
