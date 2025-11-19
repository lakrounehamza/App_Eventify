package com.eventify.eventify.service.impl;

import com.eventify.eventify.dto.request.RegistrationCreateRequest;
import com.eventify.eventify.dto.request.RegistrationUpdateRequest;
import com.eventify.eventify.dto.response.RegistrationResponse;
import com.eventify.eventify.entity.Event;
import com.eventify.eventify.entity.Registration;
import com.eventify.eventify.entity.User;
import com.eventify.eventify.exception.NotFoundException;
import com.eventify.eventify.mapper.RegistrationMapper;
import com.eventify.eventify.repository.EventRepository;
import com.eventify.eventify.repository.RegistrationRepository;
import com.eventify.eventify.repository.UserRepository;
import com.eventify.eventify.service.RegistrationService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RegistrationServiceImpl implements RegistrationService {

    private final RegistrationMapper registrationMapper;
    private final RegistrationRepository registrationRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    @Override
    public RegistrationResponse save(RegistrationCreateRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new NotFoundException(
                        "User not found with id: " + request.getUserId()));

        Event event = eventRepository.findById(request.getEventId())
                .orElseThrow(() -> new NotFoundException(
                        "Event not found with id: " + request.getEventId()));

        Registration registration = registrationMapper.toEntity(request);

        registration.setUser(user);
        registration.setEvent(event);
        registration.setOrganizerId(event.getOrganizerId());

        Registration saved = registrationRepository.save(registration);
        return registrationMapper.toResponse(saved);
    }

    @Override
    public RegistrationResponse getRegistrationById(UUID id) {
        Optional<Registration> registration = registrationRepository.findById(id);
        if (registration.isPresent())
            return registrationMapper.toResponse(registration.get());
        throw new NotFoundException("nout  found  user  a  id : " + id);
    }

    @Override
    public RegistrationResponse update(UUID id, RegistrationUpdateRequest request) {

        Registration registration = registrationRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Registration not found with id: " + id));

        if (request.getStatus() != null && !request.getStatus().isEmpty())
            registration.setStatus(request.getStatus());

        if (request.getRegisteredAt() != null)
            registration.setRegisteredAt(request.getRegisteredAt());

        if (request.getUserId() != null) {
            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> new NotFoundException("User not found with id: " + request.getUserId()));
            registration.setUser(user);
        }

        if (request.getEventId() != null) {
            Event event = eventRepository.findById(request.getEventId())
                    .orElseThrow(() -> new NotFoundException("Event not found with id: " + request.getEventId()));
            registration.setEvent(event);
        }

        Registration updated = registrationRepository.save(registration);
        return registrationMapper.toResponse(updated);
    }

    @Override
    public String delete(UUID id) {
        Optional<Registration> registration = registrationRepository.findById(id);
        if (registration.isPresent()) {
            registrationRepository.deleteById(id);
            return "supression  avec  secss";
        }

        throw new NotFoundException("nout  found  user pour  seprission a  id : " + id);
    }

    @Override
    public Page<RegistrationResponse> getAll(Pageable pageable) {
        Page<Registration> list = registrationRepository.findAll(pageable);
        if (list.getTotalElements() < 1)
            throw new NotFoundException("trouvé aucan reistaration");
        return list.map(registrationMapper::toResponse);
    }
}
