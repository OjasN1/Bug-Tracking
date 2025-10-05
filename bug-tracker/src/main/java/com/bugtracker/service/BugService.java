package com.bugtracker.service;

import com.bugtracker.dto.BugRequestDTO;
import com.bugtracker.dto.BugResponseDTO;
import com.bugtracker.dto.BugSummaryDTO;
import com.bugtracker.model.Bug;
import com.bugtracker.model.User;
import com.bugtracker.repository.BugRepository;
import com.bugtracker.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BugService {

    private final BugRepository bugRepo;
    private final UserRepository userRepo;

    // ✅ Constructor-based injection (recommended)
    public BugService(BugRepository bugRepo, UserRepository userRepo) {
        this.bugRepo = bugRepo;
        this.userRepo = userRepo;
    }

    public BugResponseDTO createBug(BugRequestDTO dto) {
        User assignedTo = userRepo.findById(dto.getAssignedToId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Bug bug = new Bug(dto.getTitle(), dto.getDescription(), dto.getStatus(), assignedTo);
        bug = bugRepo.save(bug);

        return new BugResponseDTO(
                bug.getId(), bug.getTitle(), bug.getDescription(), bug.getStatus(),
                bug.getAssignedTo().getEmail(), bug.getCreatedAt(), bug.getUpdatedAt()
        );
    }

    public List<BugResponseDTO> getAllBugs() {
        return bugRepo.findAll()
                .stream()
                .map(bug -> new BugResponseDTO(
                        bug.getId(), bug.getTitle(), bug.getDescription(), bug.getStatus(),
                        bug.getAssignedTo() != null ? bug.getAssignedTo().getEmail() : null,
                        bug.getCreatedAt(), bug.getUpdatedAt()
                ))
                .collect(Collectors.toList());
    }

    public BugResponseDTO updateBugStatus(Long bugId, String status) {
        Bug bug = bugRepo.findById(bugId)
                .orElseThrow(() -> new RuntimeException("Bug not found"));

        bug.setStatus(status);
        bugRepo.save(bug);

        return new BugResponseDTO(
                bug.getId(), bug.getTitle(), bug.getDescription(), bug.getStatus(),
                bug.getAssignedTo() != null ? bug.getAssignedTo().getEmail() : null,
                bug.getCreatedAt(), bug.getUpdatedAt()
        );
    }

    public List<BugResponseDTO> getBugsAssignedToCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return bugRepo.findByAssignedTo(user)
                .stream()
                .map(bug -> new BugResponseDTO(
                        bug.getId(), bug.getTitle(), bug.getDescription(), bug.getStatus(),
                        bug.getAssignedTo() != null ? bug.getAssignedTo().getEmail() : null,
                        bug.getCreatedAt(), bug.getUpdatedAt()
                )).collect(Collectors.toList());
    }

    public void deleteBug(Long id) {
        bugRepo.deleteById(id);
    }

    public BugSummaryDTO getBugSummary() {
        long open = bugRepo.countByStatus("OPEN");
        long inProgress = bugRepo.countByStatus("IN_PROGRESS");
        long resolved = bugRepo.countByStatus("RESOLVED");

        return new BugSummaryDTO(open, inProgress, resolved);
    }
}
