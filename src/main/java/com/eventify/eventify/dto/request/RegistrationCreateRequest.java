package com.eventify.eventify.dto.request;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;
import java.util.UUID;

public class RegistrationCreateRequest {
    @NotNull
    private UUID userId;
    @NotNull
    private UUID eventId;

    private LocalDateTime registeredAt;

    private String status ;
}
