package com.bugtracker.repository;

import com.bugtracker.model.Bug;
import com.bugtracker.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BugRepository extends JpaRepository<Bug, Long> {
    List<Bug> findByAssignedTo(User user);
    long countByStatus(String status);
}
