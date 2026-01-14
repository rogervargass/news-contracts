package com.newsplatform.contracts.events;

import com.newsplatform.contracts.events.envelope.Actor;
import com.newsplatform.contracts.events.envelope.EventEnvelope;
import com.newsplatform.contracts.events.envelope.EventMetadata;
import com.newsplatform.contracts.events.envelope.posts.PostCreatedData;
import com.newsplatform.contracts.events.types.EventType;
import com.newsplatform.contracts.events.types.Role;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertNotNull;

class ContractsSmokeTest {
    @Test
    void shouldCreateEnvelope() {
        var metadata = new EventMetadata(
                UUID.randomUUID().toString(),
                1,
                Instant.now(),
                "post-service",
                UUID.randomUUID().toString(),
                "traceId",
                "spanId"
        );

        var actor = new Actor("user-123", Role.AUTHOR);
        var data = new PostCreatedData("post-1", "user-123", "Hello", "DRAFT");

        var envelope = new EventEnvelope<>(EventType.PostCreated, metadata, actor, data);
        assertNotNull(envelope);
    }
}
