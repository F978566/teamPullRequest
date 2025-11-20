package org.example.data.mapper;

import org.example.data.entity.TeamEntity;
import org.example.domain.entity.Team;
import org.example.domain.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class TeamMapper {
    private final UserMapper userMapper;

    @Autowired
    public TeamMapper(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    public Team toDomain(TeamEntity teamEntity) {
        return new Team(
                teamEntity.getName(),
                teamEntity
                        .getMembers()
                        .stream()
                        .map(userMapper::toDomain)
                        .toArray(User[]::new)
        );
    }
}
