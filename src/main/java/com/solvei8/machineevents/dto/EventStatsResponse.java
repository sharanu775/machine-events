package com.solvei8.machineevents.dto;

public class EventStatsResponse {

    private String machineId;
    private long totalEvents;
    private long totalDurationMs;
    private long totalDefects;

    public EventStatsResponse(
            String machineId,
            long totalEvents,
            long totalDurationMs,
            long totalDefects
    ) {
        this.machineId = machineId;
        this.totalEvents = totalEvents;
        this.totalDurationMs = totalDurationMs;
        this.totalDefects = totalDefects;
    }

    public String getMachineId() {
        return machineId;
    }

    public long getTotalEvents() {
        return totalEvents;
    }

    public long getTotalDurationMs() {
        return totalDurationMs;
    }

    public long getTotalDefects() {
        return totalDefects;
    }
}
