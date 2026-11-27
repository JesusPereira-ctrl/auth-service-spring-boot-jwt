package com.app.authclient.exceptions.dto;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorRequestBodyResponse(
        String message,
        List<String> details,
        int status,
        String path,
        LocalDateTime timestamp
) {
}
