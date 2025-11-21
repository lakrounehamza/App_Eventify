package com.eventify.eventify.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RegistrationCreateRequest {
    @NotNull
    private UUID userId;
    @NotNull
    private UUID eventId;

    private LocalDateTime registeredAt;

    private String status ;
}
