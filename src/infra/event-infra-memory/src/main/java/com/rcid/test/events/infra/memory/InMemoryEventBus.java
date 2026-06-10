package com.rcid.test.events.infra.memory;

import com.rcid.test.core.events.model.DomainEvent;
import com.rcid.test.core.events.port.out.EventBus;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class InMemoryEventBus implements EventBus {

    @Override
    public void publish(DomainEvent event) {
        log.info("Publishing event: {} - Type: {}", event.getId(), event.getType());
        // Simple in-memory publication logic (could use an application event publisher or a list)
    }
}
