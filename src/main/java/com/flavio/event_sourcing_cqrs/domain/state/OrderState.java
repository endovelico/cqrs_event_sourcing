package com.flavio.event_sourcing_cqrs.domain.state;

import java.util.UUID;

public record OrderState(
        UUID id,
        String customerId,
        boolean shipped
) {
    public static OrderState empty() {
        return new OrderState(null, null, false);
    }
}

