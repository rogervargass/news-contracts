package com.newsplatform.contracts.events.envelope.users;

public record UserRoleChangedData(
        String userId,
        String oldRole,
        String newRole
) {
}
