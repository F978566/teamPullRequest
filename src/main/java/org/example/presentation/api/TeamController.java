package org.example.presentation.api;

import org.example.application.command.command.CreateTeamCommand;
import org.example.application.exceptions.AlreadyExistException;
import org.example.application.command.handler.CreateTeamCommandHandler;
import org.example.application.exceptions.NotFoundException;
import org.example.application.query.handler.GetTeamByNameQueryHandler;
import org.example.presentation.api.error.HttpError;
import org.example.presentation.api.error.HttpResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/team")
public class TeamController {
    public final CreateTeamCommandHandler createTeamCommandHandler;
    public final GetTeamByNameQueryHandler getTeamByNameQueryHandler;

    public TeamController(
        CreateTeamCommandHandler createTeamCommandHandler,
        GetTeamByNameQueryHandler getTeamByNameQueryHandler
    ) {
        this.createTeamCommandHandler = createTeamCommandHandler;
        this.getTeamByNameQueryHandler = getTeamByNameQueryHandler;
    }

    @GetMapping
    public String hello() {
        return "hello";
    }

    @PostMapping("/add")
    public ResponseEntity<?> createTeam(@RequestBody CreateTeamCommand createTeamCommand) {
        try {
            CreateTeamCommand res = createTeamCommandHandler.execute(createTeamCommand);
            Map<String, Object> response = Map.of("team", res);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (AlreadyExistException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
                    new HttpError(new HttpResponse(
                        "TEAM_EXISTS",
                        "team_name already exists"
                    ))
            );
        }
    }

    @GetMapping("/get")
    public ResponseEntity<?> getTeamByName(
            @RequestParam(name = "team_name") String teamName
    ) {
        try {
            return ResponseEntity.ok(getTeamByNameQueryHandler.execute(teamName));
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new HttpError(new HttpResponse(
                        "NOT_FOUND",
                        "resource not found"
                    ))
            );
        }
    }
}
