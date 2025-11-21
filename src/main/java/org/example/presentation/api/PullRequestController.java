package org.example.presentation.api;

import org.example.application.command.handler.CreatePullRequestCommandHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/pullRequest")
public class PullRequestController {
    private final CreatePullRequestCommandHandler createPullRequestCommandHandler;

    @Autowired
    public PullRequestController(CreatePullRequestCommandHandler createPullRequestCommandHandler) {
        this.createPullRequestCommandHandler = createPullRequestCommandHandler;
    }

    @PostMapping
    public ResponseEntity<?> createPullRequest() {
        createPullRequestCommandHandler.execute();
        return ResponseEntity.status(HttpStatus.OK).build();
    }
}
