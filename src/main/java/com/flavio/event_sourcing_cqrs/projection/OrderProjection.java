package com.flavio.event_sourcing_cqrs.projection;

import com.flavio.event_sourcing_cqrs.domain.event.DomainEvent;
import com.flavio.event_sourcing_cqrs.domain.event.OrderCreated;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class OrderProjection {

    private final Map<UUID, OrderView> views = new ConcurrentHashMap<>();

    public void handle(DomainEvent event) {

        if (event instanceof OrderCreated e) {
            views.put(
                    e.aggregateId(),
                    new OrderView(e.aggregateId(), e.customerId())
            );
        }
    }

    public OrderView get(UUID id) {
        return views.get(id);
    }
}
