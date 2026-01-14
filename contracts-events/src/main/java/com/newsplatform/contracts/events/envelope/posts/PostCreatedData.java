package com.newsplatform.contracts.events.envelope.posts;

public record PostCreatedData(
        String postId,
        String authorId,
        String title,
        String status
) {
}
