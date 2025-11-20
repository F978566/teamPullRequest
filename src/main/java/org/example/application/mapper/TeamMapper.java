package org.example.application.mapper;

import org.example.application.dto.TeamMemberDto;
import org.example.application.dto.TeamResponseDto;
import org.example.domain.entity.Team;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component("dtoTeamMapper")
public class TeamMapper {
    private final TeamMemberMapper teamMemberMapper;

    @Autowired
    public TeamMapper(TeamMemberMapper teamMemberMapper) {
        this.teamMemberMapper = teamMemberMapper;
    }

    public TeamResponseDto fromDomain(Team team) {
        return new TeamResponseDto(
                team.teamName(),
                Arrays.stream(team.members())
                        .map(teamMemberMapper::fromDomain)
                        .toArray(TeamMemberDto[]::new)
        );
    }
}
