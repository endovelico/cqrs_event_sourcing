package com.flavio.event_sourcing_cqrs.command.command;

import java.util.UUID;

public record CreateOrderCommand(
        UUID orderId,
        String customerId
) {}
