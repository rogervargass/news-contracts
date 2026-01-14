package com.newsplatform.contracts.events.envelope;

import java.time.Instant;

public record EventMetadata(
        String eventId,
        int eventVersion,
        Instant occurredAt,
        String producer,
        String correlationId,
        String traceId,
        String spanId
) {
}
