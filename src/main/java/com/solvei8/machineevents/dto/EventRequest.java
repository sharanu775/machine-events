package com.solvei8.machineevents.dto;

import jakarta.validation.constraints.*;
import java.time.Instant;

public class EventRequest {

    @NotBlank
    private String eventId;

    @NotNull
    private Instant eventTime;

    @NotBlank
    private String machineId;

    @Positive
    private long durationMs;

    @Min(0)
    private int defectCount;

    // getters and setters

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public Instant getEventTime() {
        return eventTime;
    }

    public void setEventTime(Instant eventTime) {
        this.eventTime = eventTime;
    }

    public String getMachineId() {
        return machineId;
    }

    public void setMachineId(String machineId) {
        this.machineId = machineId;
    }

    public long getDurationMs() {
        return durationMs;
    }

    public void setDurationMs(long durationMs) {
        this.durationMs = durationMs;
    }

    public int getDefectCount() {
        return defectCount;
    }

    public void setDefectCount(int defectCount) {
        this.defectCount = defectCount;
    }
}
