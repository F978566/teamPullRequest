package org.example.presentation.api;

import org.example.application.command.command.CreatePullRequestCommand;
import org.example.application.command.handler.CreatePullRequestCommandHandler;
import org.example.application.dto.PullRequestResponseDto;
import org.example.application.exceptions.AlreadyExistException;
import org.example.application.exceptions.NotFoundException;
import org.example.presentation.api.error.HttpError;
import org.example.presentation.api.error.HttpResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/pullRequest")
public class PullRequestController {
    private final CreatePullRequestCommandHandler createPullRequestCommandHandler;

    @Autowired
    public PullRequestController(CreatePullRequestCommandHandler createPullRequestCommandHandler) {
        this.createPullRequestCommandHandler = createPullRequestCommandHandler;
    }

    @PostMapping("/create")
    public ResponseEntity<?> createPullRequest(
            @RequestBody CreatePullRequestCommand createPullRequestCommand
            ) {
        try {
            PullRequestResponseDto prDto = createPullRequestCommandHandler.execute(createPullRequestCommand);
            Map<String, Object> response = Map.of("pr", prDto);
            return ResponseEntity.status(HttpStatus.OK).body(response);
        } catch (NotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new HttpError(new HttpResponse(
                        "NOT_FOUN",
                        "resource not found"
                    ))
            );
        } catch (AlreadyExistException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                    new HttpError(new HttpResponse(
                        "PR_EXISTS",
                        "PR id already exists"
                    ))
            );
        }
    }
}
