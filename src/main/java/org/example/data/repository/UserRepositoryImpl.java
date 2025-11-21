package org.example.data.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.example.data.entity.TeamEntity;
import org.example.data.entity.UserEntity;
import org.example.data.mapper.UserMapper;
import org.example.domain.entity.User;
import org.example.domain.repository.UserRepository;
import org.example.domain.repository.response.Error;
import org.example.domain.repository.response.Response;
import org.example.domain.repository.response.Success;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepositoryImpl implements UserRepository {
    @PersistenceContext
    private EntityManager entityManager;

    private final UserMapper userMapper;

    @Autowired
    public UserRepositoryImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public Response<Void> createUser(
        String userId,
        String username,
        boolean isActive,
        String teamName
    ) {
        try {
            TeamEntity teamEntity = entityManager.find(TeamEntity.class, teamName);

            UserEntity user = new UserEntity(userId, username, teamEntity, isActive);
            entityManager.merge(user);

            return new Success<>();
        } catch (Exception e) {
            return new Error<>();
        }
    }

    @Override
    public Response<Void> setIsActive(String userId, boolean isActive) {
        try {
            Query q = entityManager.createNativeQuery(
            """
             update user_entity
             set is_active = :isActive
             where user_id = :userId
             """
            );

            q.setParameter("isActive", isActive);
            q.setParameter("userId", userId);

            q.executeUpdate();

            return new Success<>();
        } catch (Exception e) {
            return new Error<>();
        }
    }

    @Override
    public Response<User> getUserById(String userId) {
        try {
            UserEntity userEntity = entityManager.find(UserEntity.class, userId);

            return new Success<>(
                userMapper.toDomain(userEntity)
            );
        } catch (Exception e) {
            return new Error<>();
        }
    }

    @Override
    public Response<List<String>> getLessBusyUsersFromTeam(
            String[] excludeUsersId,
            String teamName
    ) {
        try {
            Query query = entityManager.createNativeQuery(
            """
                select u.user_id from user_entity u
                left join pull_request pr on pr.user_id = u.user_id
                where u.user_id != :excludeUsersId
                and u.team_name = :teamName
                group by u.user_id
                order by count(pr.pull_request_id) ASC
                limit 2
                """,
                String.class
            );

            query.setParameter("excludeUsersId", excludeUsersId[0]);
            query.setParameter("teamName", teamName);

            return new Success<>(query.getResultList());
        } catch (Exception e) {
            return new Error<>();
        }
    }
}
