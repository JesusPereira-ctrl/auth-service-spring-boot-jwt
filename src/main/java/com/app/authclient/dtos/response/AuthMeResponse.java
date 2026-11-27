package com.app.authclient.dtos.response;

import java.time.LocalDateTime;

public record AuthMeResponse(
        String firstName,
        String lastName,
        String email,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
