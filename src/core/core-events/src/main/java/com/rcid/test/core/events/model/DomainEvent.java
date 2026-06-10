package com.rcid.test.core.events.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class DomainEvent {
    private String id;
    private String type;
    private Object payload;
}

