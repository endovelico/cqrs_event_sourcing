package com.flavio.event_sourcing_cqrs.command.api;

import com.flavio.event_sourcing_cqrs.command.command.CreateOrderCommand;
import com.flavio.event_sourcing_cqrs.command.handler.CreateOrderHandler;

@RestController
@RequestMapping("/orders")
public class OrderCommandController {

    private final CreateOrderHandler handler;

    public OrderCommandController(CreateOrderHandler handler) {
        this.handler = handler;
    }

    @PostMapping
    public void create(@RequestBody CreateOrderCommand cmd) {
        handler.handle(cmd);
    }
}
