package org.example.application.command.handler;

import org.springframework.transaction.annotation.Transactional;
import org.example.application.command.command.CreateTeamCommand;
import org.example.application.dto.TeamMemberDto;
import org.example.application.exceptions.AlreadyExistException;
import org.example.domain.entity.Team;
import org.example.domain.repository.TeamRepository;
import org.example.domain.repository.UserRepository;
import org.example.domain.repository.response.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class CreateTeamCommandHandler {
    private final TeamRepository teamRepository;
    private final UserRepository userRepository;

    @Autowired
    public CreateTeamCommandHandler(
        TeamRepository teamRepository,
        UserRepository userRepository
    ) {
        this.teamRepository = teamRepository;
        this.userRepository = userRepository;
    }

    public CreateTeamCommand execute(
        CreateTeamCommand createTeamCommand
    ) throws AlreadyExistException {
        Team team = teamRepository.getTeam(createTeamCommand.team_name()).data;

        if (team != null)
            throw new AlreadyExistException(
                    createTeamCommand.team_name() + " team is already exist"
            );

        teamRepository.createTeam(createTeamCommand.team_name());

        for (TeamMemberDto teamMemberDto : createTeamCommand.members()) {
            Response<Void> res = userRepository.createUser(
                teamMemberDto.user_id(),
                teamMemberDto.username(),
                teamMemberDto.is_active(),
                createTeamCommand.team_name()
            );

        }

        return createTeamCommand;
    }
}
