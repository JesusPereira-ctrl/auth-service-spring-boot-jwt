package com.app.authclient.dtos.response;

public record TokenResponse(
        String tokenType,
        String token,
        String message,
        Boolean status
) {
}
