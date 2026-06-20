package com.flavio.event_sourcing_cqrs.projection;

import java.util.UUID;

public record OrderView(UUID id, String customerId) {}
