package com.eventify.eventify.mapper;

import com.eventify.eventify.dto.request.RegistrationCreateRequest;
import com.eventify.eventify.dto.response.RegistrationResponse;
import com.eventify.eventify.entity.Registration;
import org.mapstruct.*;

import java.util.List;
@Mapper(componentModel = "spring")
public interface RegistrationMapper {

    RegistrationResponse toResponse(Registration registration);

    List<RegistrationResponse> toResponseList(List<Registration> registrations);

    @Mapping(target = "user", ignore = true)
    @Mapping(target = "event", ignore = true)
    Registration toEntity(RegistrationCreateRequest request);
}
