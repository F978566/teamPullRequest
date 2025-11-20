package org.example.application.mapper;

import org.example.application.dto.UserDto;
import org.example.domain.entity.User;
import org.springframework.stereotype.Component;

@Component("userDtoMapper")
public class UserMapper {
    public UserDto fromDomain(User user) {
        return new UserDto(
            user.userId(),
            user.username(),
            user.teamName(),
            user.isActive()
        );
    }
}
