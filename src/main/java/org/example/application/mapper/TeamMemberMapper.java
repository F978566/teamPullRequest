package org.example.application.mapper;

import org.example.application.dto.TeamMemberDto;
import org.example.domain.entity.User;
import org.springframework.stereotype.Component;

@Component
public class TeamMemberMapper {
    public TeamMemberDto fromDomain(User user) {
        return new TeamMemberDto(
            user.userId(),
            user.username(),
            user.isActive()
        );
    }
}
