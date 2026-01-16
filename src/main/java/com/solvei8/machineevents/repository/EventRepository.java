package com.solvei8.machineevents.repository;

import com.solvei8.machineevents.model.MachineEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface EventRepository
        extends JpaRepository<MachineEvent, Long> {

    Optional<MachineEvent> findByEventId(String eventId);

    List<MachineEvent> findByMachineIdAndEventTimeBetween(
            String machineId,
            Instant start,
            Instant end
    );
}
