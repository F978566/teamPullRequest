package org.example.data.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import org.example.data.entity.TeamEntity;
import org.example.data.entity.UserEntity;
import org.example.domain.repository.UserRepository;
import org.example.domain.repository.response.Error;
import org.example.domain.repository.response.Response;
import org.example.domain.repository.response.Success;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl implements UserRepository {
    @PersistenceContext
    private EntityManager entityManager;


    @Override
    public Response<Void> createUser(
            String userId,
            String username,
            boolean isActive,
            String teamName
    ) {
//        try {

//        Query query = entityManager.createNativeQuery("""
//            insert into user_entity (user_id, username, is_active, team_name)
//            values (:userId, :username, :isActive, :teamName)
//            on conflict (userId)
//            do update set
//            username = :username
//            isActive = :isActive
//            teamName = :teamName
//            """);
//
//        query.setParameter("userId", userId);
//        query.setParameter("username", username);
//        query.setParameter("isActive", isActive);
//        query.setParameter("teamName", teamName);
//
//        query.executeUpdate();

        TeamEntity teamEntity = entityManager.find(TeamEntity.class, teamName);

        UserEntity user = new UserEntity(userId, username, teamEntity, isActive);
        entityManager.merge(user);

        return new Success<>();
//        } catch (Exception e) {
//            return new Error<>();
//        }
    }
}
