package com.flavio.event_sourcing_cqrs.domain.event;

import java.time.Instant;
import java.util.UUID;

public record OrderCreated(
        UUID aggregateId,
        Instant occurredAt,
        String customerId
) implements DomainEvent {}