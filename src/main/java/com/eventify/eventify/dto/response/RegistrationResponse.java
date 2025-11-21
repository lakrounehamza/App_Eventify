package com.eventify.eventify.dto.response;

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
public class RegistrationResponse {
    private UUID id;
    private UUID userId;
    private String userName;
    private UUID eventId;
    private String eventTitle;
    private LocalDateTime registeredAt;
    private String status;
}