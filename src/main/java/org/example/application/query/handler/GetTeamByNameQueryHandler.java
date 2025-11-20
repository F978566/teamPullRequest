package org.example.application.query.handler;

import jakarta.transaction.Transactional;
import org.example.application.dto.TeamResponseDto;
import org.example.application.exceptions.NotFoundException;
import org.example.application.mapper.TeamMapper;
import org.example.domain.entity.Team;
import org.example.domain.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class GetTeamByNameQueryHandler {
    private final TeamRepository teamRepository;
    private final TeamMapper teamMapper;

    @Autowired
    public GetTeamByNameQueryHandler(
            TeamRepository teamRepository,
            @Qualifier("dtoTeamMapper") TeamMapper teamMapper
    ) {
        this.teamRepository = teamRepository;
        this.teamMapper = teamMapper;
    }

    public TeamResponseDto execute(String teamName) throws NotFoundException {
        Team team = teamRepository.getTeam(teamName).data;

        if (team == null)
            throw new NotFoundException(teamName + " not found");

        return teamMapper.fromDomain(team);
    }
}
