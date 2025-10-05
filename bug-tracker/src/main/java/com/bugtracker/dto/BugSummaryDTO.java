package com.bugtracker.dto;

public class BugSummaryDTO {
    private long openCount;
    private long inProgressCount;
    private long resolvedCount;

    public BugSummaryDTO(long openCount, long inProgressCount, long resolvedCount) {
        this.openCount = openCount;
        this.inProgressCount = inProgressCount;
        this.resolvedCount = resolvedCount;
    }

    public long getOpenCount() {
        return openCount;
    }

    public long getInProgressCount() {
        return inProgressCount;
    }

    public long getResolvedCount() {
        return resolvedCount;
    }
}
