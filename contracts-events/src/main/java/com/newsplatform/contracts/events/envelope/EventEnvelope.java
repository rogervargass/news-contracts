package com.newsplatform.contracts.events.envelope;

import com.newsplatform.contracts.events.types.EventType;

public record EventEnvelope<T>(
        EventType eventType,
        EventMetadata metadata,
        Actor actor,
        T data
) {
}
