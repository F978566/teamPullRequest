package org.example.data.mapper;

import org.example.data.entity.UserEntity;
import org.example.domain.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {
    public UserEntity fromDomain(User user) {
        return new UserEntity(
                user.userId(),
                user.username(),
                user.isActive()
        );
    }

    public User toDomain(UserEntity userEntity) {
        return new User(
                userEntity.getUserId(),
                userEntity.getUsername(),
                userEntity.getActive(),
                userEntity.getTeam().getName()
        );
    }
}
