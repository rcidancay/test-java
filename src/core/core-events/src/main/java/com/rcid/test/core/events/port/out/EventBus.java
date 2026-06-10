package com.rcid.test.core.events.port.out;

import com.rcid.test.core.events.model.DomainEvent;

public interface EventBus {
    void publish(DomainEvent event);
}

