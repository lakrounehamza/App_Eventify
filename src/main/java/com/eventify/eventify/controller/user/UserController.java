package com.eventify.eventify.controller.user;

import com.eventify.eventify.dto.request.RegistrationCreateRequest;
import com.eventify.eventify.dto.response.UserResponse;
import com.eventify.eventify.dto.response.RegistrationResponse;
import com.eventify.eventify.service.RegistrationService;
import com.eventify.eventify.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;
    private final RegistrationService registrationService;

    @GetMapping("/profile")
    public ResponseEntity<UserResponse> getProfile(@AuthenticationPrincipal UserDetails userDetails) {
        String email = userDetails.getUsername();
        UserResponse response = userService.findByEmail(email);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/events/{id}/register")
    public ResponseEntity<RegistrationResponse> registerEvent(
            @PathVariable UUID id,
            @AuthenticationPrincipal UserDetails userDetails) {

        UUID userId = userService.getUserIdByEmail(userDetails.getUsername());

        RegistrationCreateRequest request = RegistrationCreateRequest.builder()
                .userId(userId)
                .eventId(id)
                .registeredAt(LocalDateTime.now())
                .status("PENDING")
                .build();

        RegistrationResponse response = registrationService.save(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/registrations")
    public Page<RegistrationResponse> getAllRegistrations(Pageable pageable) {
        return registrationService.getAll(pageable);
    }
}