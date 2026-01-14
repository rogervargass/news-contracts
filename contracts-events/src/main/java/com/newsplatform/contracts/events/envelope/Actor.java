package com.newsplatform.contracts.events.envelope;

import com.newsplatform.contracts.events.types.Role;

public record Actor(
        String actorId,
        Role actorRole
) {}
