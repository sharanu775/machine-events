package com.solvei8.machineevents.service;

import com.solvei8.machineevents.dto.EventRequest;
import com.solvei8.machineevents.model.MachineEvent;
import com.solvei8.machineevents.repository.EventRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.Instant;
import java.util.List;
import com.solvei8.machineevents.dto.EventStatsResponse;

@Service
public class EventService {

    private final EventRepository repository;

    public EventService(EventRepository repository) {
        this.repository = repository;
    }

    public void ingestEvent(EventRequest request) {

        MachineEvent event = repository
                .findByEventId(request.getEventId())
                .orElseGet(MachineEvent::new);

        event.setEventId(request.getEventId());
        event.setEventTime(request.getEventTime());
        event.setMachineId(request.getMachineId());
        event.setDurationMs(request.getDurationMs());
        event.setDefectCount(request.getDefectCount());
        event.setReceivedTime(Instant.now());

        repository.save(event);
    }

public EventStatsResponse getStats(
        String machineId,
        Instant start,
        Instant end
) 
{
    List<MachineEvent> events =
            repository.findByMachineIdAndEventTimeBetween(
                    machineId, start, end
            );

    long totalDuration = 0;
    long totalDefects = 0;

    for (MachineEvent event : events) {
        totalDuration += event.getDurationMs();
        totalDefects += event.getDefectCount();
    }

    return new EventStatsResponse(
            machineId,
            events.size(),
            totalDuration,
            totalDefects
    );
}
}

