package com.flavio.event_sourcing_cqrs.domain.aggregate;

import com.flavio.event_sourcing_cqrs.domain.event.DomainEvent;
import com.flavio.event_sourcing_cqrs.domain.event.OrderCreated;
import com.flavio.event_sourcing_cqrs.domain.reducer.OrderReducer;
import com.flavio.event_sourcing_cqrs.domain.state.OrderState;

import java.time.Instant;
import java.util.*;
import java.util.ArrayList;

public class OrderAggregate {

    private final List<DomainEvent> newEvents = new ArrayList<>();
    private OrderState state = OrderState.empty();

    public OrderAggregate() {

    }

    public OrderAggregate(List<DomainEvent> history) {
        history.forEach(this::apply);
    }

    public void create(UUID id, String customerId) {
        if (state.id() != null) {
            throw new IllegalStateException("Order already exists");
        }

        raise(new OrderCreated(id, Instant.now(), customerId));
    }

    public static OrderAggregate rehydrate(List<DomainEvent> history) {
        OrderAggregate aggregate = new OrderAggregate();
        history.forEach(aggregate::apply);
        return aggregate;
    }

    private void raise(DomainEvent event) {
        apply(event);
        newEvents.add(event);
    }

    private void apply(DomainEvent event) {
        state = OrderReducer.reduce(state, event);
    }

    public List<DomainEvent> pullEvents() {
        var events = List.copyOf(newEvents);
        newEvents.clear();
        return events;
    }
}
