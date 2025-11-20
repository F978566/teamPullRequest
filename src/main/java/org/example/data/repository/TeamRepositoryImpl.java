package org.example.data.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;
import org.example.data.entity.TeamEntity;
import org.example.data.mapper.TeamMapper;
import org.example.data.mapper.UserMapper;
import org.example.domain.entity.Team;
import org.example.domain.repository.TeamRepository;
import org.example.domain.repository.response.Error;
import org.example.domain.repository.response.Response;
import org.example.domain.repository.response.Success;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class TeamRepositoryImpl implements TeamRepository {
    @PersistenceContext
    private EntityManager entityManager;

    private final TeamMapper teamMapper;
    
    @Autowired
    public TeamRepositoryImpl(
        TeamMapper teamMapper
    ) {
        this.teamMapper = teamMapper;
    }


    @Override
    public Response<Void> createTeam(String teamName) {
        try {
            TeamEntity teamEntity = new TeamEntity();
            teamEntity.setName(teamName);
            entityManager.persist(teamEntity);
            return new Success<>();
        } catch (Exception e) {
            return new Error<>();
        }
    }

    @Override
    public Response<Team> getTeam(String name) {
        try {
            TypedQuery<TeamEntity> query = entityManager.createQuery(
                    "FROM TeamEntity WHERE name = :teamName", TeamEntity.class);
            query.setParameter("teamName", name);
            TeamEntity teamEntity = query.getSingleResult();
            Team team = teamMapper.toDomain(teamEntity);
            return new Success<>(team);
        } catch (Exception e) {
            return new Error<>();
        }
    }
}
