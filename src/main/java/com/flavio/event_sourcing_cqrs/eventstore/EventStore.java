package com.flavio.event_sourcing_cqrs.eventstore;

import com.flavio.event_sourcing_cqrs.domain.event.DomainEvent;

import java.util.*;
import java.util.UUID;

public interface EventStore {
    List<DomainEvent> load(UUID aggregateId);
    void append(UUID aggregateId, List<DomainEvent> events);
}
