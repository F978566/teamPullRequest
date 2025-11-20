package org.example.application.command.command;

import org.example.application.dto.TeamMemberDto;

public record CreateTeamCommand(
    String team_name,
    TeamMemberDto[] members
) {}
