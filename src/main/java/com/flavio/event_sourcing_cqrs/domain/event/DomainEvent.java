package com.flavio.event_sourcing_cqrs.domain.event;

import java.time.Instant;
import java.util.UUID;

public interface DomainEvent {
    UUID aggregateId();
    Instant occurredAt();
}