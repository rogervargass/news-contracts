package com.newsplatform.contracts.events.envelope.posts;

import java.time.Instant;

public record PostPublishedData(
        String postId,
        String slug,
        String editorId,
        Instant publishedAt
) {
}
