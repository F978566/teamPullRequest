package org.example.domain.repository;

import org.example.domain.entity.Team;
import org.example.domain.repository.response.Response;

public interface TeamRepository {
    Response<Void> createTeam(String teamName);
    
    Response<Team> getTeam(String name);
}
