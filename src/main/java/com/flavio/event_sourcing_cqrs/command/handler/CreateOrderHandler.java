package com.flavio.event_sourcing_cqrs.command.handler;

import com.flavio.event_sourcing_cqrs.command.command.CreateOrderCommand;
import com.flavio.event_sourcing_cqrs.domain.aggregate.OrderAggregate;
import com.flavio.event_sourcing_cqrs.eventstore.EventStore;
import org.springframework.stereotype.Service;

@Service
public class CreateOrderHandler {

    private final EventStore eventStore;

    public CreateOrderHandler(EventStore eventStore) {
        this.eventStore = eventStore;
    }

    public void handle(CreateOrderCommand cmd) {

        var history = eventStore.load(cmd.orderId());
        var aggregate = OrderAggregate.rehydrate(history);

        aggregate.create(cmd.orderId(), cmd.customerId());

        eventStore.append(cmd.orderId(), aggregate.pullEvents());
    }
}
