package com.eventify.eventify.mapper;

import com.eventify.eventify.dto.request.UserRegisterRequest;
import com.eventify.eventify.dto.request.UserUpdateRequest;
import com.eventify.eventify.dto.response.UserResponse;
import com.eventify.eventify.entity.User;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {


    User toEntity(UserRegisterRequest request);

    UserResponse toResponse(User user);

}