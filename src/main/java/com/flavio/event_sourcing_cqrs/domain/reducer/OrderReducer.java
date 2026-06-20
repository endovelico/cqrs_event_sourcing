package com.flavio.event_sourcing_cqrs.domain.reducer;

import com.flavio.event_sourcing_cqrs.domain.event.DomainEvent;
import com.flavio.event_sourcing_cqrs.domain.event.OrderCreated;
import com.flavio.event_sourcing_cqrs.domain.state.OrderState;

public class OrderReducer {

    public static OrderState reduce(OrderState state, DomainEvent event) {

        if (event instanceof OrderCreated e) {
            return new OrderState(
                    e.aggregateId(),
                    e.customerId(),
                    false
            );
        }

        return state;
    }
}
