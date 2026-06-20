package com.flavio.event_sourcing_cqrs.projection;

import java.util.List;
import com.flavio.event_sourcing_cqrs.domain.event.DomainEvent;
import org.springframework.stereotype.Component;

@Component
public class EventPublisher {

    private final OrderProjection projection;

    public EventPublisher(OrderProjection projection) {
        this.projection = projection;
    }

    public void publish(List<DomainEvent> events) {
        events.forEach(projection::handle);
    }
}
