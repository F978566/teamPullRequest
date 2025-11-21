package org.example.domain.repository;

import org.example.domain.entity.User;
import org.example.domain.repository.response.Response;

import java.util.List;

public interface UserRepository {
    Response<Void> createUser(
            String userId,
            String username,
            boolean isActive,
            String teamName
    );

    Response<Void> setIsActive(String userId, boolean isActive);

    Response<User> getUserById(String userId);

    Response<List<String>> getLessBusyUsersFromTeam(
            String[] excludeUsersId,
            String teamName
    );
}
