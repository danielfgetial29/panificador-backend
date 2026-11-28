package com.planificador.planificador_backend.exception;

import java.time.Instant;
import java.util.Map;

public record ApiError(
        String timestamp,
        int status,
        String error,
        String message,
        Map<String, String> errors
) {
    public static ApiError of(int status, String error, String message, Map<String, String> errors) {
        return new ApiError(Instant.now().toString(), status, error, message, errors);
    }

    public static ApiError of(int status, String error, String message) {
        return of(status, error, message, Map.of());
    }
}
