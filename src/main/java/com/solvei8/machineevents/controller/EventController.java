package com.solvei8.machineevents.controller;

import com.solvei8.machineevents.dto.EventRequest;
import com.solvei8.machineevents.service.EventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.solvei8.machineevents.dto.EventStatsResponse;
import java.time.Instant;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService service;

    public EventController(EventService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Void> ingest(
            @Valid @RequestBody EventRequest request
    ) {
        service.ingestEvent(request);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

@GetMapping("/stats")
public ResponseEntity<EventStatsResponse> stats(
        @RequestParam String machineId,
        @RequestParam Instant start,
        @RequestParam Instant end
) {
    return ResponseEntity.ok(
            service.getStats(machineId, start, end)
    );
}
}
