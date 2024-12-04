package br.com.skilslmanager.springapi.api.auth.mappers;

import br.com.skilslmanager.springapi.api.auth.dtos.UserRequest;
import br.com.skilslmanager.springapi.api.auth.dtos.UserResponse;
import br.com.skilslmanager.springapi.core.models.User;

public interface UserMapper {
    UserResponse toUserResponse(User user);
    User toUser(UserRequest userRequest);
}
