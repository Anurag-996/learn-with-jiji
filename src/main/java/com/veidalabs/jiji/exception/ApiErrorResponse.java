package com.veidalabs.jiji.exception;

import java.time.OffsetDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ApiErrorResponse {
    private final OffsetDateTime timestamp;
    private final int status;
    private final String message;
}
