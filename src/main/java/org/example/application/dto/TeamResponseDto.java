package org.example.application.dto;

public record TeamResponseDto(
    String team_name,
    TeamMemberDto[] members
) {}
