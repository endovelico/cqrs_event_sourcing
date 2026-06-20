package com.flavio.event_sourcing_cqrs.eventstore;

import com.flavio.event_sourcing_cqrs.domain.event.DomainEvent;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class InMemoryEventStore implements EventStore {

    private final Map<UUID, List<DomainEvent>> store = new ConcurrentHashMap<>();

    public List<DomainEvent> load(UUID id) {
        return store.getOrDefault(id, List.of());
    }

    public void append(UUID id, List<DomainEvent> events) {
        store.computeIfAbsent(id, k -> new ArrayList<>()).addAll(events);
    }
}
